package com.leehk.shoppingMall.order;

import com.leehk.shoppingMall.global.response.CustomException;
import com.leehk.shoppingMall.global.response.ErrorCode;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class OrderTest {

    @Test
    void create_Success() {
        // given & when
        Order order = new Order(
                "APP001",
                "U001",
                "I001",
                "Hong",
                "Seoul",
                "Keyboard",
                "30000"
        );

        // then
        assertThat(order.getOrderId()).hasSize(4);
        assertThat(order.getApplicantKey()).isEqualTo("APP001");
        assertThat(order.getUserId()).isEqualTo("U001");
        assertThat(order.getItemId()).isEqualTo("I001");
        assertThat(order.getName()).isEqualTo("Hong");
        assertThat(order.getAddress()).isEqualTo("Seoul");
        assertThat(order.getItemName()).isEqualTo("Keyboard");
        assertThat(order.getPrice()).isEqualTo("30000");
        assertThat(order.getStatus()).isEqualTo("N");
    }

    @Test
    void load_Success() {
        // given
        Order order = new Order(
                "APP001",
                "U001",
                "I001",
                "Hong",
                "Seoul",
                "Keyboard",
                "30000"
        );

        // when
        order.load();

        // then
        assertThat(order.getStatus()).isEqualTo("Y");
    }

    @Test
    void load_Fail_InvalidStatus() throws Exception {
        // given
        Order order = new Order(
                "APP001",
                "U001",
                "I001",
                "Hong",
                "Seoul",
                "Keyboard",
                "30000"
        );
        setStatus(order, "Y");

        // when & then
        assertThatThrownBy(order::load)
                .isInstanceOf(CustomException.class)
                .hasMessage(ErrorCode.INVALID_ORDER_STATUS.getMessage());
    }

    private void setStatus(Order order, String status) throws Exception {
        Field field = Order.class.getDeclaredField("status");
        field.setAccessible(true);
        field.set(order, status);
    }
}
