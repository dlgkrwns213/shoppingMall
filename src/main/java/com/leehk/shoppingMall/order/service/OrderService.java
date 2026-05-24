package com.leehk.shoppingMall.order.service;

import com.leehk.shoppingMall.global.log.MonitoringLog;
import com.leehk.shoppingMall.order.Order;
import com.leehk.shoppingMall.order.Repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;

    @MonitoringLog("ORDER_SAVE")
    public Order save(Order order) {
        return orderRepository.save(order);
    }

    @MonitoringLog("ORDER_SAVE_ALL")
    public List<Order> saveAll(List<Order> orders) {
        return orderRepository.saveAll(orders);
    }

    @Transactional(readOnly = true)
    @MonitoringLog("ORDER_GET_ALL")
    public List<Order> getAll() {
        return orderRepository.findAll();
    }
}
