package com.leehk.shoppingMall.ftp.generator;

import com.leehk.shoppingMall.order.Order;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class FtpFileContentGeneratorTest {

    private final FtpFileContentGenerator generator = new FtpFileContentGenerator();

    @Test
    void generate_Success() {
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
        String result = generator.generate(List.of(order));

        // then
        assertThat(result).contains("^U001^I001^APP001^Hong^Seoul^Keyboard^30000");
        assertThat(result).endsWith("\n");
    }
}
