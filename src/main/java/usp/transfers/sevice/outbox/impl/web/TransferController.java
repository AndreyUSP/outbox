package usp.transfers.sevice.outbox.impl.web;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import usp.transfers.sevice.outbox.api.services.TransferService;
import usp.transfers.sevice.outbox.beans.MoneyTransfer;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api/transfer")
public class TransferController {

    private final TransferService service;

    public TransferController(TransferService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<?> transfer(@RequestBody TransferRequest req) {
        MoneyTransfer t = service.transfer(req.fromUserId, req.toUserId, req.amount);
        return ResponseEntity.ok(t);
    }

    public static class TransferRequest {
        public String fromUserId;
        public String toUserId;
        public BigDecimal amount;
    }
}