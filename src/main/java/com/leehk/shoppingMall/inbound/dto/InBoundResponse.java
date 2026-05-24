package com.leehk.shoppingMall.inbound.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record InBoundResponse (
        @JsonProperty("APPLICANT_KEY")
        String applicantKey,

        @JsonProperty("ORDER_TB_CONN")
        String orderTbConn,

        @JsonProperty("SHIPMENT_TB_CONN")
        String shipmentTbConn,

        @JsonProperty("FTP_CONN")
        String ftpConn,

        @JsonProperty("SAMPLE_DATA")
        String sampleData
) {
}