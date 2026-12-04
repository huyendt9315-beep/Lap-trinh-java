package freshvend.backend.controller;

import freshvend.backend.entity.Refund;
import freshvend.backend.service.RefundService;

import org.springframework.web.bind.annotation.*;
import org.springframework.context.annotation.Profile;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;

@RestController
@Profile("demo")
@RequestMapping("/api/v1/refunds")
public class RefundController {

    private final RefundService service;

    public RefundController(RefundService service) {
        this.service = service;
    }

    @PostMapping("/{refundId}/confirm")
    @Transactional
    public RefundResponse confirmRefund(
            @PathVariable Long refundId) {

        Refund refund = service.confirmRefund(refundId);

        return new RefundResponse(
                refund.getId(),
                refund.getPayment().getId(),
                refund.getAmountVnd(),
                refund.getStatus(),
                refund.getCompletedAt()
        );
    }

    public record RefundResponse(
            Long refundId,
            Long paymentId,
            Long amountVnd,
            String status,
            OffsetDateTime completedAt) {
    }
}