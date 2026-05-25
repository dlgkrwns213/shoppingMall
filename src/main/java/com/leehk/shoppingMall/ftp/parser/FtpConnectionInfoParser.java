package com.leehk.shoppingMall.ftp.parser;

import com.leehk.shoppingMall.ftp.dto.FtpConnectionInfo;
import com.leehk.shoppingMall.global.response.CustomException;
import com.leehk.shoppingMall.global.response.ErrorCode;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;

@Component
public class FtpConnectionInfoParser {

    private final ObjectMapper objectMapper = new ObjectMapper();

    public FtpConnectionInfo parse(String ftpConn) {
        try {
            JsonNode node = objectMapper.readTree(ftpConn);

            return new FtpConnectionInfo(
                    node.get("host").asText(),
                    node.get("port").asInt(),
                    node.get("username").asText(),
                    node.get("password").asText(),
                    node.has("remoteDir") ? node.get("remoteDir").asText() : "/"
            );
        } catch (Exception e) {
            throw new CustomException(ErrorCode.FTP_CONNECTION_INFO_PARSE_ERROR, e);
        }
    }
}
