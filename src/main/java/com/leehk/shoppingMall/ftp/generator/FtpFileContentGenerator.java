package com.leehk.shoppingMall.ftp.generator;

import com.leehk.shoppingMall.order.Order;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class FtpFileContentGenerator {

    public String generate(List<Order> orders) {
        return orders.stream()
                .map(order -> String.join("^",
                        order.getOrderId(),
                        order.getUserId(),
                        order.getItemId(),
                        order.getApplicantKey(),
                        order.getName(),
                        order.getAddress(),
                        order.getItemName(),
                        order.getPrice()
                ))
                .collect(Collectors.joining("\n")) + "\n";
    }
}
