package com.leehk.shoppingMall.shipment;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Column;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.concurrent.ThreadLocalRandom;

@Entity
@Table(name = "SHIPMENT_TB")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Shipment {

    @Id
    @Column(name = "SHIPMENT_ID", nullable = false, length = 4)
    private String shipmentId;

    @Column(name = "APPLICANT_KEY", nullable = false)
    private String applicantKey;

    @Column(name = "ORDER_ID", nullable = false)
    private String orderId;

    @Column(name = "ITEM_ID", nullable = false)
    private String itemId;

    @Column(name = "ADDRESS", nullable = false)
    private String address;

    public Shipment(
            String applicantKey,
            String orderId,
            String itemId,
            String address
    ) {
        this.shipmentId = makeShipmentId();
        this.applicantKey = applicantKey;
        this.orderId = orderId;
        this.itemId = itemId;
        this.address = address;
    }

    private String makeShipmentId() {
        int randomInteger = ThreadLocalRandom.current().nextInt(26000);
        char prefix = (char) ('A' + (randomInteger / 1000));
        int number = randomInteger % 1000;

        return "%c%03d".formatted(prefix, number);
    }
}