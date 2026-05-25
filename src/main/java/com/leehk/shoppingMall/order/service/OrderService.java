package com.leehk.shoppingMall.order.service;

import com.leehk.shoppingMall.global.log.MonitoringLog;
import com.leehk.shoppingMall.inbound.dto.DbConnectionResult;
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
    public List<Order> saveAll(DbConnectionResult orderDbConn, List<Order> orders) {
        return orderRepository.saveAll(orderDbConn, orders);
    }

    @MonitoringLog("ORDER_FIND_PENDING")
    public List<Order> findPendingOrders(DbConnectionResult orderDbConn) {
        return orderRepository.findPendingOrders(orderDbConn);
    }

    @MonitoringLog("ORDER_STATUS_UPDATE")
    public void updateStatusLoaded(DbConnectionResult orderDbConn, List<Order> orders) {
        orderRepository.updateStatusLoaded(orderDbConn, orders);
    }
}
