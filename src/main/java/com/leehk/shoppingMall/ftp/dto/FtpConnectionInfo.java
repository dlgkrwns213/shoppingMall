package com.leehk.shoppingMall.ftp.dto;

public record FtpConnectionInfo(
        String host,
        int port,
        String username,
        String password,
        String remoteDir
) {
}
