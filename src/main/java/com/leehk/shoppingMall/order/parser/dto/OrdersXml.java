package com.leehk.shoppingMall.order.parser.dto;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlElementWrapper;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;

import java.util.List;

public record OrdersXml(

        @JacksonXmlProperty(localName = "HEADER")
        @JacksonXmlElementWrapper(useWrapping = false)
        List<OrderHeaderXml> headers,

        @JacksonXmlProperty(localName = "ITEM")
        @JacksonXmlElementWrapper(useWrapping = false)
        List<OrderItemXml> items

) {
}
