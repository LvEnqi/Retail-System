package com.retail.retailsystem.dao;

import com.retail.retailsystem.entity.Order;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface OrderMapper {

    @Insert("INSERT INTO order_info(order_id, order_type, order_state, amount) " +
            "VALUES(#{orderId}, #{orderType}, #{orderState}, #{amount})")
    int insertOrder(Order order);

    @Select("SELECT * FROM order_info ORDER BY create_time DESC")
    List<Order> list();

    @Update("UPDATE order_info SET order_state = #{state} WHERE order_id = #{orderId}")
    void updateState(@Param("orderId") String orderId, @Param("state") String state);
}
