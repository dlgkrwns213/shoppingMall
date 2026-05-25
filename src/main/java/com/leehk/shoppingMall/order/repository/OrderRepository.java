package com.leehk.shoppingMall.order.repository;

import com.leehk.shoppingMall.order.Order;

import java.util.List;

public interface OrderRepository {

    List<Order> saveAll(String orderDbConn, List<Order> orders);

    List<Order> findPendingOrders(String orderDbConn);

    void updateStatusLoaded(String orderDbConn, List<Order> orders);
}
