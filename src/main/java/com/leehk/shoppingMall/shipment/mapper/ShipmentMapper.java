package com.leehk.shoppingMall.shipment.mapper;

import com.leehk.shoppingMall.order.Order;
import com.leehk.shoppingMall.shipment.Shipment;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ShipmentMapper {

    public List<Shipment> toShipments(List<Order> orders) {
        return orders.stream()
                .map(order -> new Shipment(
                        order.getApplicantKey(),
                        order.getOrderId(),
                        order.getItemId(),
                        order.getAddress()
                ))
                .toList();
    }
}
