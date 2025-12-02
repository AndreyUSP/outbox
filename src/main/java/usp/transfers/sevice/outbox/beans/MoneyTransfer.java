package usp.transfers.sevice.outbox.beans;

import lombok.Data;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Data
public class MoneyTransfer {
    private Long id;
    private String fromUser;
    private String toUser;
    private BigDecimal amount;
    private OffsetDateTime createdAt;
}