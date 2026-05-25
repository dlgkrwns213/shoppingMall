package com.leehk.shoppingMall.shipment.service;

import com.leehk.shoppingMall.global.log.MonitoringLog;
import com.leehk.shoppingMall.inbound.dto.InBoundResult;
import com.leehk.shoppingMall.order.Order;
import com.leehk.shoppingMall.order.service.OrderService;
import com.leehk.shoppingMall.shipment.Shipment;
import com.leehk.shoppingMall.shipment.mapper.ShipmentMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class ShipmentBatchService {

    private final OrderService orderService;
    private final ShipmentMapper shipmentMapper;
    private final ShipmentService shipmentService;

    @MonitoringLog("SHIPMENT_BATCH")
    public void execute(InBoundResult result) {
        List<Order> pendingOrders = orderService.findPendingOrders(result.orderDbConn());

        if (pendingOrders.isEmpty()) {
            log.info("[SHIPMENT_BATCH] 배치 대상 주문 없음 applicantKey={}", result.applicantKey());
            return;
        }

        List<Shipment> shipments = shipmentMapper.toShipments(pendingOrders);

        shipmentService.saveAll(result.shipmentDbConn(), shipments);

        orderService.updateStatusLoaded(result.orderDbConn(), pendingOrders);

        log.info(
                "[SHIPMENT_BATCH] 배치 처리 완료 applicantKey={}, count={}",
                result.applicantKey(),
                pendingOrders.size()
        );
    }
}
