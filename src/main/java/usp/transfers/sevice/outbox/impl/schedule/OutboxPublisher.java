package usp.transfers.sevice.outbox.impl.schedule;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import usp.transfers.sevice.outbox.beans.OutboxMessage;
import usp.transfers.sevice.outbox.impl.db.dao.OutboxMapper;

import java.util.List;

@Component
public class OutboxPublisher {

    private static final Logger log = LoggerFactory.getLogger(OutboxPublisher.class);
    private final OutboxMapper mapper;

    public OutboxPublisher(OutboxMapper mapper) {
        this.mapper = mapper;
    }

    @Scheduled(fixedDelayString = "${outbox.publisher.poll-interval-ms:5000}")
    public void publish() {
        List<OutboxMessage> pending = mapper.findPending();

        for (OutboxMessage msg : pending) {
            log.info("Publishing event {} payload={}", msg.getEventType(), msg.getPayload());

            //TODO integrate with Kafka

            mapper.markProcessed(msg.getId());
        }
    }
}
