package com.leehk.shoppingMall.inbound.dto;

public record InBoundResult(
        String applicantKey,
        String orderDbConn,
        String shipmentDbConn,
        String ftpConn,
        String sampleXml
) {
}
