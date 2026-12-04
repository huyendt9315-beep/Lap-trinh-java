package freshvend.backend.service;

import freshvend.backend.entity.Order;
import freshvend.backend.entity.OrderItem;
import freshvend.backend.entity.Payment;
import freshvend.backend.entity.Refund;

import freshvend.backend.repository.OrderRepository;
import freshvend.backend.repository.OrderItemRepository;
import freshvend.backend.repository.PaymentRepository;
import freshvend.backend.repository.RefundRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.*;

@Service
public class ReportService {

    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final PaymentRepository paymentRepository;
    private final RefundRepository refundRepository;

    public ReportService(
            OrderRepository orderRepository,
            OrderItemRepository orderItemRepository,
            PaymentRepository paymentRepository,
            RefundRepository refundRepository) {

        this.orderRepository = orderRepository;
        this.orderItemRepository = orderItemRepository;
        this.paymentRepository = paymentRepository;
        this.refundRepository = refundRepository;
    }

    @Transactional(readOnly = true)
    public Map<String, Object> getSummary() {

        ZoneId zone = ZoneId.of("Asia/Ho_Chi_Minh");
        LocalDate today = LocalDate.now(zone);

        long grossRevenue = 0;
        long totalRefund = 0;
        long todayRevenue = 0;
        long totalItems = 0;

        Map<LocalDate, Long> daily = new LinkedHashMap<>();
        Map<String, Long> productSales = new LinkedHashMap<>();

        Map<String, Long> methodRevenue = new LinkedHashMap<>();
        Map<String, Long> methodRefund = new LinkedHashMap<>();
        Map<String, Long> methodTransactions = new LinkedHashMap<>();

        List<String> methods = List.of(
                "CASH", "QR", "MOMO", "ZALOPAY", "CARD");

        for (String method : methods) {
            methodRevenue.put(method, 0L);
            methodRefund.put(method, 0L);
            methodTransactions.put(method, 0L);
        }

        for (int i = 6; i >= 0; i--) {
            daily.put(today.minusDays(i), 0L);
        }

        for (Payment payment : paymentRepository.findAll()) {

            if (payment.getPaidAt() == null) {
                continue;
            }

            if (!"PAID".equals(payment.getStatus())
                    && !"REFUNDED".equals(payment.getStatus())) {
                continue;
            }

            long amount = payment.getAmountVnd();
            String method = payment.getMethod();

            grossRevenue += amount;

            methodRevenue.merge(method, amount, Long::sum);
            methodTransactions.merge(method, 1L, Long::sum);

            LocalDate date = payment.getPaidAt()
                    .atZoneSameInstant(zone).toLocalDate();

            if (date.equals(today)) {
                todayRevenue += amount;
            }

            if (daily.containsKey(date)) {
                daily.merge(date, amount, Long::sum);
            }
        }

        for (Refund refund :
                refundRepository.findByStatus("COMPLETED")) {

            long amount = refund.getAmountVnd();

            totalRefund += amount;

            String method = refund.getPayment().getMethod();

            methodRefund.merge(method, amount, Long::sum);

            if (refund.getCompletedAt() != null) {

                LocalDate date = refund.getCompletedAt()
                        .atZoneSameInstant(zone).toLocalDate();

                if (date.equals(today)) {
                    todayRevenue -= amount;
                }

                if (daily.containsKey(date)) {
                    daily.merge(date, -amount, Long::sum);
                }
            }
        }

        List<Order> completedOrders =
                orderRepository.findByStatus("COMPLETED");

        for (Order order : completedOrders) {

            List<OrderItem> items =
                    orderItemRepository.findByOrder_Id(order.getId());

            for (OrderItem item : items) {

                long quantity = item.getQty();

                totalItems += quantity;

                productSales.merge(
                        item.getProduct().getName(),
                        quantity,
                        Long::sum);
            }
        }

        String topProduct = productSales.entrySet()
                .stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("Chua co");

        List<Map<String, Object>> dailyRevenue = new ArrayList<>();

        daily.forEach((date, revenue) -> {

            Map<String, Object> row = new LinkedHashMap<>();

            row.put("date", date.toString());
            row.put("revenueVnd", revenue);

            dailyRevenue.add(row);
        });

        List<Map<String, Object>> products = new ArrayList<>();

        productSales.entrySet()
                .stream()
                .sorted(Map.Entry.<String, Long>comparingByValue()
                        .reversed())
                .forEach(entry -> {

                    Map<String, Object> row = new LinkedHashMap<>();

                    row.put("name", entry.getKey());
                    row.put("quantity", entry.getValue());

                    products.add(row);
                });

        List<Map<String, Object>> paymentMethods = new ArrayList<>();

        Set<String> allMethods = new LinkedHashSet<>(methods);

        allMethods.addAll(methodRevenue.keySet());
        allMethods.addAll(methodRefund.keySet());

        for (String method : allMethods) {

            long revenue = methodRevenue.getOrDefault(method, 0L);
            long refund = methodRefund.getOrDefault(method, 0L);
            long transactions =
                    methodTransactions.getOrDefault(method, 0L);

            Map<String, Object> row = new LinkedHashMap<>();

            row.put("method", method);
            row.put("transactions", transactions);
            row.put("grossRevenueVnd", revenue);
            row.put("refundVnd", refund);
            row.put("netRevenueVnd", revenue - refund);

            paymentMethods.add(row);
        }

        Map<String, Object> result = new LinkedHashMap<>();

        result.put("todayRevenueVnd", todayRevenue);
        result.put("grossRevenueVnd", grossRevenue);
        result.put("totalRefundVnd", totalRefund);
        result.put("netRevenueVnd", grossRevenue - totalRefund);
        result.put("completedOrders", completedOrders.size());
        result.put("totalItemsSold", totalItems);
        result.put("topProduct", topProduct);
        result.put("dailyRevenue", dailyRevenue);
        result.put("productSales", products);
        result.put("paymentMethods", paymentMethods);

        return result;
    }
}