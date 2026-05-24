package com.leehk.shoppingMall.order.mapper;

import com.leehk.shoppingMall.order.Order;
import com.leehk.shoppingMall.order.parser.dto.OrderHeaderXml;
import com.leehk.shoppingMall.order.parser.dto.OrderItemXml;
import com.leehk.shoppingMall.order.parser.dto.OrdersXml;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class OrderMapperTest {

    private final OrderMapper mapper = new OrderMapper();

    @Test
    void toOrders_Success() {
        OrdersXml ordersXml = new OrdersXml(
                List.of(new OrderHeaderXml("U001", "홍길동", "서울", "N")),
                List.of(new OrderItemXml("U001", "I001", "키보드", 30000))
        );

        List<Order> orders = mapper.toOrders("APP001", ordersXml);

        assertThat(orders).hasSize(1);

        Order order = orders.get(0);
        assertThat(order.getApplicantKey()).isEqualTo("APP001");
        assertThat(order.getUserId()).isEqualTo("U001");
        assertThat(order.getItemId()).isEqualTo("I001");
        assertThat(order.getName()).isEqualTo("홍길동");
        assertThat(order.getItemName()).isEqualTo("키보드");
        assertThat(order.getPrice()).isEqualTo("30000");
        assertThat(order.getStatus()).isEqualTo("N");
    }
}