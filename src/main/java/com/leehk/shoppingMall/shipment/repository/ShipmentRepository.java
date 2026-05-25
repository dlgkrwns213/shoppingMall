package com.leehk.shoppingMall.shipment.repository;

import com.leehk.shoppingMall.shipment.Shipment;
import java.util.List;

public interface ShipmentRepository {

    void saveAll(String shipmentDbConn, List<Shipment> shipments);
}
