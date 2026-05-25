package com.leehk.shoppingMall.shipment.service;

import com.leehk.shoppingMall.global.log.MonitoringLog;
import com.leehk.shoppingMall.inbound.dto.DbConnectionResult;
import com.leehk.shoppingMall.shipment.Shipment;
import com.leehk.shoppingMall.shipment.repository.ShipmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ShipmentService {

    private final ShipmentRepository shipmentRepository;

    @MonitoringLog("SHIPMENT_SAVE")
    public void saveAll(DbConnectionResult shipmentDbConn, List<Shipment> shipments) {
        shipmentRepository.saveAll(shipmentDbConn, shipments);
    }
}
