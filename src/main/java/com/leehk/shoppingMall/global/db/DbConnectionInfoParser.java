package com.leehk.shoppingMall.global.db;

import com.leehk.shoppingMall.global.response.CustomException;
import com.leehk.shoppingMall.global.response.ErrorCode;
import org.springframework.stereotype.Component;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

@Component
public class DbConnectionInfoParser {

    private final ObjectMapper objectMapper = new ObjectMapper();

    public DbConnectionInfo parse(String dbConn) {
        try {
            JsonNode node = objectMapper.readTree(dbConn);

            return new DbConnectionInfo(
                    node.get("url").asText(),
                    node.get("username").asText(),
                    node.get("password").asText()
            );
        } catch (Exception e) {
            throw new CustomException(ErrorCode.DB_CONNECTION_INFO_PARSE_ERROR, e);
        }
    }
}
