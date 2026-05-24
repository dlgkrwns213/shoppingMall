package com.leehk.shoppingMall.order.Repository;

import com.leehk.shoppingMall.order.Order;

import java.util.List;

public interface OrderRepository {

    Order save(Order order);

    List<Order> saveAll(List<Order> orders);

    List<Order> findAll();
}
