package com.leehk.shoppingMall.inbound.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record InBoundResponse (
        @JsonProperty("APPLICANT_KEY")
        String applicantKey,

        @JsonProperty("ORDER_TB_CONN")
        DbConnResponse orderTbConn,

        @JsonProperty("SHIPMENT_TB_CONN")
        DbConnResponse shipmentTbConn,

        @JsonProperty("FTP_CONN")
        FtpConnResponse ftpConn,

        @JsonProperty("SAMPLE_DATA")
        String sampleData
) {
}
