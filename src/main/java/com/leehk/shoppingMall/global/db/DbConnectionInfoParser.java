package com.leehk.shoppingMall.global.db;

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
            throw new IllegalArgumentException("DB 접속 정보 파싱 실패", e);
        }
    }
}
