package com.leehk.shoppingMall.order.repository;

import com.leehk.shoppingMall.inbound.dto.DbConnectionResult;
import com.leehk.shoppingMall.order.Order;

import java.util.List;

public interface OrderRepository {

    List<Order> saveAll(DbConnectionResult orderDbConn, List<Order> orders);

    List<Order> findPendingOrders(DbConnectionResult orderDbConn);

    void updateStatusLoaded(DbConnectionResult orderDbConn, List<Order> orders);
}
