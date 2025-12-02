package usp.transfers.sevice.outbox.impl.db.services;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import usp.transfers.sevice.outbox.api.services.TransferService;
import usp.transfers.sevice.outbox.beans.MoneyTransfer;
import usp.transfers.sevice.outbox.beans.OutboxMessage;
import usp.transfers.sevice.outbox.beans.UserAccount;
import usp.transfers.sevice.outbox.impl.db.dao.MoneyTransferMapper;
import usp.transfers.sevice.outbox.impl.db.dao.OutboxMapper;
import usp.transfers.sevice.outbox.impl.db.dao.UserAccountMapper;

import java.math.BigDecimal;
import java.util.UUID;

@Service
public class TransferServiceImpl implements TransferService {

    private final UserAccountMapper accountMapper;
    private final MoneyTransferMapper transferMapper;
    private final OutboxMapper outboxMapper;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public TransferServiceImpl(UserAccountMapper accountMapper,
                           MoneyTransferMapper transferMapper,
                           OutboxMapper outboxMapper) {
        this.accountMapper = accountMapper;
        this.transferMapper = transferMapper;
        this.outboxMapper = outboxMapper;
    }

    @Override
    public MoneyTransfer transfer(String fromUser, String toUser, BigDecimal amount) {
        return createTransfer(fromUser, toUser, amount);
    }

    @Transactional
    public MoneyTransfer createTransfer(String fromUser, String toUser, BigDecimal amount) {

        UserAccount from = accountMapper.findForUpdate(fromUser);
        UserAccount to   = accountMapper.findForUpdate(toUser);

        if (from == null || to == null)
            throw new IllegalArgumentException("User not found");

        if (from.getBalance().compareTo(amount) < 0)
            throw new IllegalArgumentException("Insufficient funds");

        from.setBalance(from.getBalance().subtract(amount));
        to.setBalance(to.getBalance().add(amount));

        accountMapper.update(from);
        accountMapper.update(to);

        MoneyTransfer t = new MoneyTransfer();
        t.setFromUser(fromUser);
        t.setToUser(toUser);
        t.setAmount(amount);

        Long id = transferMapper.insert(t);
        t.setId(id);

        try {
            String payload = objectMapper.writeValueAsString(t);

            OutboxMessage msg = new OutboxMessage();
            msg.setId(UUID.randomUUID());
            msg.setAggregateType("MoneyTransfer");
            msg.setAggregateId(id.toString());
            msg.setEventType("MoneyTransferred");
            msg.setPayload(payload);
            msg.setCreatedAt(java.time.OffsetDateTime.now());

            outboxMapper.insert(msg);

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return t;
    }
}