package com.leehk.shoppingMall.order.parser;

import com.leehk.shoppingMall.order.parser.dto.OrdersXml;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class OrderXmlParserTest {

    private final OrderXmlParser parser = new OrderXmlParser();

    @Test
    void parse_Success() {
        String xml = """
                <HEADER>
                    <USER_ID>U001</USER_ID>
                    <NAME>홍길동</NAME>
                    <ADDRESS>서울</ADDRESS>
                    <STATUS>N</STATUS>
                </HEADER>
                <ITEM>
                    <USER_ID>U001</USER_ID>
                    <ITEM_ID>I001</ITEM_ID>
                    <ITEM_NAME>키보드</ITEM_NAME>
                    <PRICE>30000</PRICE>
                </ITEM>
                """;

        OrdersXml result = parser.parse(xml);

        assertThat(result.headers()).hasSize(1);
        assertThat(result.items()).hasSize(1);
        assertThat(result.headers().get(0).userId()).isEqualTo("U001");
        assertThat(result.items().get(0).itemName()).isEqualTo("키보드");
    }
}