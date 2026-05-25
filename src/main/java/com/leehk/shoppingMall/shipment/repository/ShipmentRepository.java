package com.leehk.shoppingMall.shipment.repository;

import com.leehk.shoppingMall.inbound.dto.DbConnectionResult;
import com.leehk.shoppingMall.shipment.Shipment;
import java.util.List;

public interface ShipmentRepository {

    void saveAll(DbConnectionResult shipmentDbConn, List<Shipment> shipments);
}
