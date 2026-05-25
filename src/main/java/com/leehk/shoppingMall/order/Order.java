package com.leehk.shoppingMall.order;

import com.leehk.shoppingMall.global.response.CustomException;
import com.leehk.shoppingMall.global.response.ErrorCode;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.concurrent.ThreadLocalRandom;

@Entity
@Table(name = "ORDER_TB")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Order {

    @Id
    @Column(name = "ORDER_ID", nullable = false, length = 4)
    private String orderId;

    @Column(name = "APPLICANT_KEY", nullable = false)
    private String applicantKey;

    @Column(name = "USER_ID", nullable = false)
    private String userId;

    @Column(name = "ITEM_ID", nullable = false)
    private String itemId;

    @Column(name = "NAME", nullable = false)
    private String name;

    @Column(name = "ADDRESS", nullable = false)
    private String address;

    @Column(name = "ITEM_NAME", nullable = false)
    private String itemName;

    @Column(name = "PRICE", nullable = false)
    private String price;

    @Column(name = "STATUS", nullable = false, length = 1)
    private String status;

    public Order(
            String applicantKey,
            String userId,
            String itemId,
            String name,
            String address,
            String itemName,
            String price
    ) {
        this.orderId = makeOrderId();
        this.applicantKey = applicantKey;
        this.userId = userId;
        this.itemId = itemId;
        this.name = name;
        this.address = address;
        this.itemName = itemName;
        this.price = price;
        this.status = "N";
    }

    public static Order fromDb(
            String orderId,
            String applicantKey,
            String userId,
            String itemId,
            String name,
            String address,
            String itemName,
            String price,
            String status
    ) {
        Order order = new Order();

        order.orderId = orderId;
        order.applicantKey = applicantKey;
        order.userId = userId;
        order.itemId = itemId;
        order.name = name;
        order.address = address;
        order.itemName = itemName;
        order.price = price;
        order.status = status;

        return order;
    }

    private String makeOrderId() {
        int randomInteger = ThreadLocalRandom.current().nextInt(26000);

        char prefix = (char) ('A' + (randomInteger / 1000));
        int number = randomInteger % 1000;

        return "%c%03d".formatted(prefix, number);
    }

    public void load() {
        if (!this.status.equals("N")) {
            throw new CustomException(ErrorCode.INVALID_ORDER_STATUS);
        }

        this.status = "Y";
    }
}
