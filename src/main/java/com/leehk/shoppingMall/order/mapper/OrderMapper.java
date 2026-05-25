package com.leehk.shoppingMall.order.mapper;

import com.leehk.shoppingMall.global.response.CustomException;
import com.leehk.shoppingMall.global.response.ErrorCode;
import com.leehk.shoppingMall.order.Order;
import com.leehk.shoppingMall.order.parser.dto.OrderHeaderXml;
import com.leehk.shoppingMall.order.parser.dto.OrderItemXml;
import com.leehk.shoppingMall.order.parser.dto.OrdersXml;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Component
public class OrderMapper {

    public List<Order> toOrders(String applicantKey, OrdersXml ordersXml) {
        Map<String, OrderHeaderXml> headerMap =
                ordersXml.headers()
                        .stream()
                        .collect(Collectors.toMap(
                                OrderHeaderXml::userId,
                                Function.identity()
                        ));

        return ordersXml.items()
                .stream()
                .map(item -> toOrder(applicantKey, headerMap, item))
                .toList();
    }

    private Order toOrder(String applicantKey, Map<String, OrderHeaderXml> headerMap, OrderItemXml item) {
        OrderHeaderXml headerXml = headerMap.get(item.userId());

        if (headerXml == null) {
            throw new CustomException(ErrorCode.ORDER_HEADER_NOT_FOUND);
        }

        return new Order(
                applicantKey,
                item.userId(),
                item.itemId(),
                headerXml.name(),
                headerXml.address(),
                item.itemName(),
                String.valueOf(item.price())
        );
    }
}
