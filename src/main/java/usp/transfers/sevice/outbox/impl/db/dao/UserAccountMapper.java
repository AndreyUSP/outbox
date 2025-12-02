package usp.transfers.sevice.outbox.impl.db.dao;

import org.apache.ibatis.annotations.*;
import usp.transfers.sevice.outbox.beans.UserAccount;

@Mapper
public interface UserAccountMapper {

    @Select("SELECT user_id, balance FROM user_account WHERE user_id = #{userId} FOR UPDATE")
    UserAccount findForUpdate(String userId);

    @Update("UPDATE user_account SET balance = #{balance} WHERE user_id = #{userId}")
    void update(UserAccount acc);
}
