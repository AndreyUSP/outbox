package usp.transfers.sevice.outbox.beans;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class UserAccount {
    private String userId;
    private BigDecimal balance;
}
