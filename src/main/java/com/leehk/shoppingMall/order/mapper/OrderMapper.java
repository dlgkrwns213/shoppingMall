package com.leehk.shoppingMall.order.mapper;

import com.leehk.shoppingMall.global.response.CustomException;
import com.leehk.shoppingMall.global.response.ErrorCode;
import com.leehk.shoppingMall.order.Order;
import com.leehk.shoppingMall.order.parser.dto.OrderHeaderXml;
import com.leehk.shoppingMall.order.parser.dto.OrderItemXml;
import com.leehk.shoppingMall.order.parser.dto.OrdersXml;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class OrderMapper {

    public List<Order> toOrders(String applicantKey, OrdersXml ordersXml) {
        if (ordersXml.getHeaders() == null || ordersXml.getHeaders().isEmpty()) {
            throw new CustomException(ErrorCode.ORDER_HEADER_NOT_FOUND);
        }

        if (ordersXml.getItems() == null || ordersXml.getItems().isEmpty()) {
            throw new CustomException(ErrorCode.BAD_REQUEST);
        }

        OrderHeaderXml headerXml = ordersXml.getHeaders().get(0);

        return ordersXml.getItems()
                .stream()
                .map(item -> toOrder(applicantKey, headerXml, item))
                .toList();
    }

    private Order toOrder(String applicantKey, OrderHeaderXml headerXml, OrderItemXml item) {
        return new Order(
                applicantKey,
                item.getUserId(),
                item.getItemId(),
                headerXml.getName(),
                headerXml.getAddress(),
                item.getItemName(),
                String.valueOf(item.getPrice())
        );
    }
}
