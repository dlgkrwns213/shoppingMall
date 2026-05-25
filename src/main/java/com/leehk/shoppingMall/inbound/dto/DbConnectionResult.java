package com.leehk.shoppingMall.inbound.dto;

public record DbConnectionResult(
        String url,
        String id,
        String password,
        String table
) {
}
