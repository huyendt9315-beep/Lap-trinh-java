import React, { useCallback, useEffect, useMemo, useState } from 'react';
import { createRoot } from 'react-dom/client';
import { Apple, ShoppingBag, Leaf, Search, Plus, Minus, X, UserRound, LayoutDashboard, Package, Thermometer, LogOut, RefreshCw, ShieldCheck, CreditCard, CheckCircle2, AlertCircle } from 'lucide-react';
import './style.css';

const API = '/api/v1';
const MACHINE_ID = 1;
const money = (value = 0) => new Intl.NumberFormat('vi-VN').format(Number(value)) + '₫';
const imageFallback = 'https://images.unsplash.com/photo-1610832958506-aa56368176cf?w=700&q=80';

async function request(path, options = {}) {
  const response = await fetch(`${API}${path}`, {
    credentials: 'include',
    headers: { 'Content-Type': 'application/json', ...(options.headers || {}) },
    ...options
  });
  const text = await response.text();
  let data = null;
  try { data = text ? JSON.parse(text) : null; } catch { data = text; }
  if (!response.ok) {
    const message = typeof data === 'string' ? data : data?.detail || data?.message || `Yêu cầu thất bại (${response.status})`;
    throw new Error(message);
  }
  return data;
}

function App() {
  const [catalog, setCatalog] = useState([]);
  const [cart, setCart] = useState({});
  const [query, setQuery] = useState('');
  const [busy, setBusy] = useState(false);
  const [notice, setNotice] = useState({ type: '', text: '' });
  const [user, setUser] = useState(null);
  const [loginOpen, setLoginOpen] = useState(false);
  const [login, setLogin] = useState('admin');
  const [password, setPassword] = useState('');
  const [activeTab, setActiveTab] = useState('overview');
  const [products, setProducts] = useState([]);
  const [summary, setSummary] = useState(null);
  const [telemetry, setTelemetry] = useState([]);
  const [paymentMethod, setPaymentMethod] = useState('QR');
  const [cashReceived, setCashReceived] = useState('');
  const [checkoutOpen, setCheckoutOpen] = useState(false);
  const [receipt, setReceipt] = useState(null);

  const loadCatalog = useCallback(async () => {
    try { setCatalog(await request(`/machines/${MACHINE_ID}/catalog`)); }
    catch (error) { setNotice({ type: 'error', text: `Không tải được danh mục: ${error.message}` }); }
  }, []);

  const loadStaffData = useCallback(async (role = user?.role) => {
    if (!role) return;
    try {
      if (role === 'ADMIN' || role === 'OPERATOR') setProducts(await request('/products'));
      if (role === 'ADMIN') setSummary(await request('/reports/summary'));
      if (['ADMIN', 'OPERATOR', 'MAINTENANCE'].includes(role)) setTelemetry(await request(`/machines/${MACHINE_ID}/telemetry`));
    } catch (error) { setNotice({ type: 'error', text: error.message }); }
  }, [user?.role]);

  useEffect(() => { loadCatalog(); }, [loadCatalog]);
  useEffect(() => { if (user) loadStaffData(user.role); }, [user, loadStaffData]);

  const items = useMemo(() => catalog.filter(p => p.name?.toLowerCase().includes(query.toLowerCase())), [catalog, query]);
  const cartItems = useMemo(() => Object.entries(cart).map(([id, qty]) => {
    const product = catalog.find(p => String(p.productId) === id);
    return product ? { ...product, qty } : null;
  }).filter(Boolean), [cart, catalog]);
  const total = cartItems.reduce((sum, p) => sum + Number(p.priceVnd) * p.qty, 0);
  const cartCount = cartItems.reduce((sum, p) => sum + p.qty, 0);

  function changeQty(product, delta) {
    setCart(current => {
      const next = { ...current };
      const id = String(product.productId);
      const qty = (next[id] || 0) + delta;
      if (qty <= 0) delete next[id];
      else if (qty <= Number(product.quantity)) next[id] = qty;
      else setNotice({ type: 'error', text: `Sản phẩm chỉ còn ${product.quantity} phần.` });
      return next;
    });
  }

  async function signIn(event) {
    event.preventDefault(); setBusy(true);
    try {
      const csrf = await request('/auth/csrf');
      const result = await request('/auth/login', { method: 'POST', headers: { [csrf.headerName || 'X-CSRF-TOKEN']: csrf.token }, body: JSON.stringify({ login, password }) });
      setUser(result); setLoginOpen(false); setPassword(''); setNotice({ type: 'success', text: `Xin chào ${result.login}!` });
    } catch (error) { setNotice({ type: 'error', text: `Đăng nhập không thành công: ${error.message}` }); }
    finally { setBusy(false); }
  }

  async function signOut() {
    try {
      const csrf = await request('/auth/csrf');
      await request('/auth/logout', { method: 'POST', headers: { [csrf.headerName || 'X-CSRF-TOKEN']: csrf.token } });
    } catch { /* Phiên có thể đã hết hạn. */ }
    setUser(null); setActiveTab('overview'); setNotice({ type: 'success', text: 'Đã đăng xuất.' });
  }

  async function checkout() {
    if (!cartItems.length) return;
    if (paymentMethod === 'CASH' && Number(cashReceived) < total) {
      setNotice({ type: 'error', text: 'Số tiền khách đưa chưa đủ.' }); return;
    }
    setBusy(true);
    try {
      const csrf = await request('/auth/csrf');
      const csrfHeaders = { [csrf.headerName || 'X-CSRF-TOKEN']: csrf.token };
      const order = await request(`/machines/${MACHINE_ID}/orders`, { method: 'POST', headers: csrfHeaders, body: JSON.stringify({ items: cartItems.map(p => ({ productId: p.productId, quantity: p.qty })) }) });
      const payment = await request(`/orders/${order.orderId}/payments`, {
        method: 'POST',
        headers: { 'Idempotency-Key': crypto.randomUUID(), ...csrfHeaders },
        body: JSON.stringify({ method: paymentMethod, cashReceivedVnd: paymentMethod === 'CASH' ? Number(cashReceived) : null })
      });
      await request(`/orders/${order.orderId}/dispenses`, { method: 'POST', headers: csrfHeaders });
      setReceipt({ order, payment }); setCart({}); setCheckoutOpen(false); setCashReceived('');
      setNotice({ type: 'success', text: 'Thanh toán mô phỏng thành công. Đơn hàng đã được ghi nhận.' });
      await loadCatalog();
    } catch (error) { setNotice({ type: 'error', text: `Không thể hoàn tất đơn hàng: ${error.message}` }); }
    finally { setBusy(false); }
  }

  async function updateProductActive(product) {
    try {
      await request(`/products/${product.id}/active`, { method: 'PATCH', body: JSON.stringify({ active: !product.active }) });
      await loadStaffData(); setNotice({ type: 'success', text: 'Đã cập nhật trạng thái sản phẩm.' });
    } catch (error) { setNotice({ type: 'error', text: error.message }); }
  }

  const staff = Boolean(user);
  return <div className="app-shell">
    <div className="topline"><span><Leaf size={14}/> Tươi ngon mỗi ngày</span><span>Máy bán trái cây thông minh · Bảo quản 2–8°C</span></div>
    <header className="header wrap">
      <a className="brand" href="#home"><span className="brand-mark"><Apple size={25}/></span><span>fresh<span>vend</span><small>SMART FRUIT STATION</small></span></a>
      <nav><a className={!staff ? 'active' : ''} href="#home" onClick={() => setActiveTab('overview')}>Cửa hàng</a>{staff && <a className="active" href="#staff" onClick={() => setActiveTab('overview')}>Quản lý</a>}</nav>
      <div className="header-actions">{staff ? <><span className="user-pill"><UserRound size={15}/>{user.login} · {user.role}</span><button className="icon-btn" title="Đăng xuất" onClick={signOut}><LogOut size={18}/></button></> : <button className="outline-btn" onClick={() => setLoginOpen(true)}><UserRound size={16}/> Nhân viên</button>}<button className="cart-btn" onClick={() => setCheckoutOpen(true)}><ShoppingBag size={17}/> Giỏ hàng <b>{cartCount}</b></button></div>
    </header>

    <main id="home">
      <section className="hero wrap"><div className="hero-copy"><div className="eyebrow"><span/> FRESHNESS, REIMAGINED</div><h1>Chọn trái cây tươi.<br/><em>Sống khỏe mỗi ngày.</em></h1><p>Trái cây được bảo quản trong môi trường mát lành, lựa chọn nhanh chóng và thanh toán tiện lợi ngay trên màn hình.</p><a href="#products" className="primary-btn">Khám phá sản phẩm <span>↗</span></a><div className="hero-stats"><div><b>2–8°C</b><small>Nhiệt độ bảo quản</small></div><div><b>24/7</b><small>Sẵn sàng phục vụ</small></div><div><b>100%</b><small>Thanh toán mô phỏng</small></div></div></div><div className="hero-visual"><div className="hero-orbit orbit-one"/><div className="hero-orbit orbit-two"/><img src="https://images.unsplash.com/photo-1610832958506-aa56368176cf?w=1000&q=85" alt="Các loại trái cây tươi"/><div className="fresh-card"><span>✳</span><div><b>Freshness first</b><small>Fresh picks, every day</small></div></div></div></section>

      <section className="product-section wrap" id="products"><div className="section-heading"><div><div className="eyebrow">OUR SELECTION</div><h2>Trái cây <em>hôm nay</em></h2><p>Chọn món yêu thích và thêm vào giỏ hàng.</p></div><label className="search-box"><Search size={17}/><input value={query} onChange={e => setQuery(e.target.value)} placeholder="Tìm trái cây..."/></label></div>
        {notice.text && <div className={`notice ${notice.type}`}><span>{notice.type === 'error' ? <AlertCircle size={17}/> : <CheckCircle2 size={17}/>}</span>{notice.text}<button onClick={() => setNotice({ type: '', text: '' })}><X size={15}/></button></div>}
        <div className="product-grid">{items.map((p, index) => <article className="product-card" key={`${p.productId}-${p.slotId}`}><div className="product-photo"><img src={p.imageUrl || imageFallback} alt={p.name} onError={e => { e.currentTarget.src = imageFallback; }}/><span className="product-index">0{index + 1}</span>{!p.available && <span className="sold-out">Tạm hết hàng</span>}</div><div className="product-info"><div className="product-meta"><span>{p.sku || 'FRESH PICK'}</span><span>{p.quantity ?? 0} phần</span></div><h3>{p.name}</h3><div className="product-bottom"><b>{money(p.priceVnd)}</b><button disabled={!p.available || !p.quantity} onClick={() => changeQty(p, 1)} aria-label={`Thêm ${p.name}`}><Plus size={18}/></button></div></div></article>)}</div>
        {!items.length && <div className="empty-state">Không tìm thấy sản phẩm phù hợp.</div>}
      </section>

      <section className="promise wrap"><div><span>01</span><b>Tươi ngon mỗi ngày</b><small>Danh mục trái cây được cập nhật từ hệ thống.</small></div><div><span>02</span><b>Bảo quản thông minh</b><small>Theo dõi nhiệt độ và cảnh báo IoT.</small></div><div><span>03</span><b>Thanh toán tiện lợi</b><small>Tiền mặt, QR, MoMo, ZaloPay và thẻ (mô phỏng).</small></div></section>

      {staff && <section className="staff-section wrap" id="staff"><div className="section-heading"><div><div className="eyebrow">STAFF WORKSPACE</div><h2>Quản lý <em>FreshVend</em></h2><p>Xin chào {user.login}, quyền {user.role}.</p></div><button className="outline-btn" onClick={() => loadStaffData()}><RefreshCw size={15}/> Làm mới</button></div><div className="staff-tabs">{[['overview','Tổng quan',LayoutDashboard],['products','Sản phẩm',Package],['iot','Giám sát IoT',Thermometer]].map(([key,label,Icon]) => <button key={key} className={activeTab === key ? 'selected' : ''} onClick={() => setActiveTab(key)}><Icon size={16}/>{label}</button>)}</div>
        {activeTab === 'overview' && <div className="metric-grid"><div className="metric-card"><small>Vai trò hiện tại</small><b>{user.role}</b><span><ShieldCheck size={15}/> Đã xác thực</span></div><div className="metric-card"><small>Sản phẩm trong hệ thống</small><b>{products.length || '—'}</b><span><Package size={15}/> Danh mục</span></div><div className="metric-card"><small>Bản ghi cảm biến</small><b>{telemetry.length || '0'}</b><span><Thermometer size={15}/> Telemetry</span></div><div className="metric-card"><small>Doanh thu</small><b>{summary ? money(summary.netRevenueVnd ?? summary.netRevenue ?? 0) : '—'}</b><span>Thống kê từ backend</span></div></div>}
        {activeTab === 'products' && <div className="table-card"><div className="table-title"><h3>Danh mục sản phẩm</h3><span>{products.length} sản phẩm</span></div><div className="table-scroll"><table><thead><tr><th>Sản phẩm</th><th>Giá bán</th><th>Trạng thái</th><th>Thao tác</th></tr></thead><tbody>{products.map(p => <tr key={p.id}><td><b>{p.name}</b><small>{p.sku}</small></td><td>{money(p.priceVnd)}</td><td><span className={`status ${p.active ? 'on' : 'off'}`}>{p.active ? 'Đang bán' : 'Đã ẩn'}</span></td><td><button className="text-btn" onClick={() => updateProductActive(p)}>{p.active ? 'Ẩn sản phẩm' : 'Mở bán'}</button></td></tr>)}</tbody></table></div></div>}
        {activeTab === 'iot' && <div className="table-card"><div className="table-title"><h3>Dữ liệu cảm biến máy #{MACHINE_ID}</h3><span>{telemetry.length} bản ghi</span></div><div className="table-scroll"><table><thead><tr><th>Thời điểm</th><th>Nhiệt độ</th><th>Độ ẩm</th><th>Cửa máy</th><th>Thiết bị</th></tr></thead><tbody>{telemetry.slice(0,12).map(t => <tr key={t.id}><td>{t.measuredAt ? new Date(t.measuredAt).toLocaleString('vi-VN') : '—'}</td><td><b>{t.tempC}°C</b></td><td>{t.humidityPct}%</td><td>{t.doorOpen ? 'Đang mở' : 'Đã đóng'}</td><td>{t.deviceState}</td></tr>)}</tbody></table></div>{!telemetry.length && <p className="empty-inline">Chưa có dữ liệu cảm biến hoặc tài khoản không có quyền xem.</p>}</div>}
      </section>}
    </main>

    <footer className="footer"><div className="wrap footer-inner"><a className="brand footer-brand" href="#home"><span className="brand-mark"><Apple size={23}/></span><span>fresh<span>vend</span><small>SMART FRUIT STATION</small></span></a><p>FreshVend · Smart fruit vending system</p><small>© 2026 FreshVend. Đồ án học phần Lập trình Java.</small></div></footer>

    {checkoutOpen && <div className="modal-backdrop" onMouseDown={e => { if (e.target === e.currentTarget) setCheckoutOpen(false); }}><section className="modal"><button className="modal-close" onClick={() => setCheckoutOpen(false)}><X/></button><div className="eyebrow">YOUR SELECTION</div><h2>Giỏ hàng <em>của bạn</em></h2>{cartItems.length ? <><div className="cart-lines">{cartItems.map(p => <div className="cart-line" key={p.productId}><img src={p.imageUrl || imageFallback} alt=""/><div><b>{p.name}</b><small>{money(p.priceVnd)}</small></div><div className="qty-control"><button onClick={() => changeQty(p, -1)}><Minus size={14}/></button><b>{p.qty}</b><button onClick={() => changeQty(p, 1)}><Plus size={14}/></button></div></div>)}</div><div className="cart-total"><span>Tổng thanh toán</span><b>{money(total)}</b></div><label className="field-label">Phương thức thanh toán</label><div className="payment-options">{[['QR','QR'],['MOMO','MoMo'],['ZALOPAY','ZaloPay'],['CARD','Thẻ'],['CASH','Tiền mặt']].map(([v,l]) => <button key={v} className={paymentMethod === v ? 'chosen' : ''} onClick={() => setPaymentMethod(v)}>{l}</button>)}</div>{paymentMethod === 'CASH' && <label className="field-label">Tiền khách đưa<input className="text-input" type="number" min={total} value={cashReceived} onChange={e => setCashReceived(e.target.value)} placeholder={`Tối thiểu ${total}`}/></label>}<button className="primary-btn full-btn" disabled={busy} onClick={checkout}>{busy ? 'Đang xử lý...' : `Thanh toán ${money(total)}` } <CreditCard size={17}/></button><small className="demo-note">Đây là thanh toán mô phỏng phục vụ demo, không trừ tiền thật.</small></> : <div className="empty-state">Giỏ hàng đang trống. Hãy chọn trái cây trước nhé!</div>}</section></div>}

    {loginOpen && <div className="modal-backdrop" onMouseDown={e => { if (e.target === e.currentTarget) setLoginOpen(false); }}><form className="modal login-modal" onSubmit={signIn}><button type="button" className="modal-close" onClick={() => setLoginOpen(false)}><X/></button><div className="eyebrow">STAFF ACCESS</div><h2>Đăng nhập <em>nhân viên</em></h2><label className="field-label">Tên đăng nhập<input className="text-input" value={login} onChange={e => setLogin(e.target.value)} required autoComplete="username"/></label><label className="field-label">Mật khẩu<input className="text-input" type="password" value={password} onChange={e => setPassword(e.target.value)} required autoComplete="current-password"/></label><button className="primary-btn full-btn" disabled={busy}>{busy ? 'Đang đăng nhập...' : 'Đăng nhập'} <ShieldCheck size={17}/></button><small className="demo-note">Sử dụng tài khoản demo được cung cấp trong README.</small></form></div>}

    {receipt && <div className="modal-backdrop"><section className="modal receipt-modal"><div className="receipt-icon"><CheckCircle2 size={32}/></div><div className="eyebrow">PAYMENT SUCCESS</div><h2>Đặt hàng <em>thành công</em></h2><p>Mã đơn hàng: <b>#{receipt.order.orderId}</b></p><p>Mã biên nhận: <b>{receipt.order.receiptNo || 'Đã ghi nhận'}</b></p><div className="cart-total"><span>Tổng thanh toán</span><b>{money(receipt.payment.amountVnd)}</b></div>{receipt.payment.cashChangeVnd > 0 && <p>Tiền thối lại: <b>{money(receipt.payment.cashChangeVnd)}</b></p>}<small className="demo-note">Giao dịch đã được lưu. Phần cổng thanh toán và cấp phát phần cứng đang ở chế độ mô phỏng.</small><button className="primary-btn full-btn" onClick={() => setReceipt(null)}>Hoàn tất</button></section></div>}
  </div>;
}

createRoot(document.getElementById('root')).render(<React.StrictMode><App /></React.StrictMode>);
