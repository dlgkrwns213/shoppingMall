package com.leehk.shoppingMall.order.parser;

import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import com.leehk.shoppingMall.global.log.MonitoringLog;
import com.leehk.shoppingMall.global.response.CustomException;
import com.leehk.shoppingMall.global.response.ErrorCode;
import com.leehk.shoppingMall.order.parser.dto.OrdersXml;
import org.springframework.stereotype.Component;

@Component
public class OrderXmlParser {

    private final XmlMapper xmlMapper = new XmlMapper();

    @MonitoringLog("ORDER_XML_PARSE")
    public OrdersXml parse(String sampleXml) {
        try {
            String normalizedXml = normalize(sampleXml);
            return xmlMapper.readValue(normalizedXml, OrdersXml.class);
        } catch (Exception e) {
            throw new CustomException(ErrorCode.ORDER_XML_PARSE_ERROR, e);
        }
    }

    private String normalize(String sampleXml) {
        String trimmed = sampleXml.trim();

        return "<ORDERS>" + trimmed + "</ORDERS>";
    }
}
