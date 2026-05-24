package com.leehk.shoppingMall.global.db;

public record DbConnectionInfo(
        String url,
        String username,
        String password
) {
}
