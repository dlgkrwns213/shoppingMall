package com.leehk.shoppingMall.order.parser.dto;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;

public record OrderHeaderXml(

        @JacksonXmlProperty(localName = "USER_ID")
        String userId,

        @JacksonXmlProperty(localName = "NAME")
        String name,

        @JacksonXmlProperty(localName = "ADDRESS")
        String address,

        @JacksonXmlProperty(localName = "STATUS")
        String status

) {
}
