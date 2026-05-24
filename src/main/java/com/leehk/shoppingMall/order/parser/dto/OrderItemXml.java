package com.leehk.shoppingMall.order.parser.dto;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;

public record OrderItemXml(

        @JacksonXmlProperty(localName = "USER_ID")
        String userId,

        @JacksonXmlProperty(localName = "ITEM_ID")
        String itemId,

        @JacksonXmlProperty(localName = "ITEM_NAME")
        String itemName,

        @JacksonXmlProperty(localName = "PRICE")
        Integer price

) {
}
