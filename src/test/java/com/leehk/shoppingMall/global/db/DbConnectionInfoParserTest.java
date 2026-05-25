package com.leehk.shoppingMall.global.db;

import com.leehk.shoppingMall.global.response.CustomException;
import com.leehk.shoppingMall.global.response.ErrorCode;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class DbConnectionInfoParserTest {

    private final DbConnectionInfoParser parser = new DbConnectionInfoParser();

    @Test
    void parse_Success() {
        // given
        String dbConn = """
                {
                  "url": "jdbc:mysql://localhost:3306/order_db",
                  "username": "user",
                  "password": "password"
                }
                """;

        // when
        DbConnectionInfo result = parser.parse(dbConn);

        // then
        assertThat(result.url()).isEqualTo("jdbc:mysql://localhost:3306/order_db");
        assertThat(result.username()).isEqualTo("user");
        assertThat(result.password()).isEqualTo("password");
    }

    @Test
    void parse_Fail_InvalidJson() {
        // given
        String dbConn = "invalid-json";

        // when & then
        assertThatThrownBy(() -> parser.parse(dbConn))
                .isInstanceOf(CustomException.class)
                .hasMessage(ErrorCode.DB_CONNECTION_INFO_PARSE_ERROR.getMessage());
    }
}
