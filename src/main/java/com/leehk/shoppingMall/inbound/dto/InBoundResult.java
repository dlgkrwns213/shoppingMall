package com.leehk.shoppingMall.inbound.dto;

public record InBoundResult(
        String applicantKey,
        DbConnectionResult orderDbConn,
        DbConnectionResult shipmentDbConn,
        FtpConnectionResult ftpConn,
        String sampleXml
) {
}
