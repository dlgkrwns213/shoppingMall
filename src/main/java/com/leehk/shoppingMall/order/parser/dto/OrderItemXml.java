package com.leehk.shoppingMall.order.parser.dto;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OrderItemXml {

    @JacksonXmlProperty(localName = "USER_ID")
    private String userId;

    @JacksonXmlProperty(localName = "ITEM_ID")
    private String itemId;

    @JacksonXmlProperty(localName = "ITEM_NAME")
    private String itemName;

    @JacksonXmlProperty(localName = "PRICE")
    private Integer price;
}
