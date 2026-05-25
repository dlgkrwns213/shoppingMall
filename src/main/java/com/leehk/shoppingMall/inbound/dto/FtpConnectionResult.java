package com.leehk.shoppingMall.inbound.dto;

public record FtpConnectionResult(
        String url,
        int port,
        String id,
        String password,
        String path
) {
}
