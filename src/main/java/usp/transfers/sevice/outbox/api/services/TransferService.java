package usp.transfers.sevice.outbox.api.services;

import usp.transfers.sevice.outbox.beans.MoneyTransfer;

import java.math.BigDecimal;

public interface TransferService {

    MoneyTransfer transfer(String fromUser, String toUser, BigDecimal amount);
}
