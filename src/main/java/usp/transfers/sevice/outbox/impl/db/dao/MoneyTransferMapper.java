package usp.transfers.sevice.outbox.impl.db.dao;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import usp.transfers.sevice.outbox.beans.MoneyTransfer;

@Mapper
public interface MoneyTransferMapper {

    @Insert("""
        INSERT INTO money_transfer (from_user, to_user, amount) 
        VALUES (#{fromUser}, #{toUser}, #{amount}) RETURNING id
    """)
    Long insert(MoneyTransfer t);
}