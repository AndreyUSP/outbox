package usp.transfers.sevice.outbox.impl.db.dao;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import usp.transfers.sevice.outbox.beans.OutboxMessage;

import java.util.List;
import java.util.UUID;

@Mapper
public interface OutboxMapper {

    @Insert("""
        INSERT INTO outbox (id, aggregate_type, aggregate_id, event_type, payload, created_at)
        VALUES (#{id}, #{aggregateType}, #{aggregateId}, #{eventType}, #{payload}, #{createdAt})
    """)
    void insert(OutboxMessage m);

    @Select("""
        SELECT * FROM outbox
        WHERE processed = false
        ORDER BY created_at
        LIMIT 100
    """)
    List<OutboxMessage> findPending();

    @Update("""
        UPDATE outbox SET processed = true, processed_at = now() WHERE id = #{id}
    """)
    void markProcessed(UUID id);
}
