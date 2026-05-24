package com.leehk.shoppingMall.order.service;

import com.leehk.shoppingMall.global.log.MonitoringLog;
import com.leehk.shoppingMall.order.Order;
import com.leehk.shoppingMall.order.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;

    @MonitoringLog("ORDER_SAVE_ALL")
    public List<Order> saveAll(String orderDbConn, List<Order> orders) {
        return orderRepository.saveAll(orderDbConn, orders);
    }
}
