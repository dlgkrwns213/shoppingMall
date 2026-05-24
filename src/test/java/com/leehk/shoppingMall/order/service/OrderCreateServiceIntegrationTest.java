package com.leehk.shoppingMall.order.service;

import com.leehk.shoppingMall.inbound.dto.InBoundResult;
import com.leehk.shoppingMall.order.Order;
import com.leehk.shoppingMall.order.Repository.OrderJpaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class OrderCreateServiceIntegrationTest {

    @Autowired
    private OrderCreateService orderCreateService;

    @Autowired
    private OrderJpaRepository orderJpaRepository;

    @BeforeEach
    void setUp() {
        orderJpaRepository.deleteAll();
    }

    @Test
    void create_Success() {
        // given
        InBoundResult result = new InBoundResult(
                "APP001",
                "orderDbConn",
                "shipmentDbConn",
                "ftpConn",
                """
                <HEADER>
                    <USER_ID>U001</USER_ID>
                    <NAME>Hong</NAME>
                    <ADDRESS>Seoul</ADDRESS>
                    <STATUS>N</STATUS>
                </HEADER>
                <ITEM>
                    <USER_ID>U001</USER_ID>
                    <ITEM_ID>I001</ITEM_ID>
                    <ITEM_NAME>Keyboard</ITEM_NAME>
                    <PRICE>30000</PRICE>
                </ITEM>
                """
        );

        // when
        orderCreateService.create(result);

        // then
        List<Order> orders = orderJpaRepository.findAll();

        assertThat(orders).hasSize(1);

        Order order = orders.get(0);
        assertThat(order.getApplicantKey()).isEqualTo("APP001");
        assertThat(order.getUserId()).isEqualTo("U001");
        assertThat(order.getItemId()).isEqualTo("I001");
        assertThat(order.getName()).isEqualTo("Hong");
        assertThat(order.getAddress()).isEqualTo("Seoul");
        assertThat(order.getItemName()).isEqualTo("Keyboard");
        assertThat(order.getPrice()).isEqualTo("30000");
        assertThat(order.getStatus()).isEqualTo("N");
    }
}
