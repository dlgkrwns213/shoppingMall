package com.leehk.shoppingMall.ftp.parser;

import com.leehk.shoppingMall.ftp.dto.FtpConnectionInfo;
import com.leehk.shoppingMall.global.response.CustomException;
import com.leehk.shoppingMall.global.response.ErrorCode;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class FtpConnectionInfoParserTest {

    private final FtpConnectionInfoParser parser = new FtpConnectionInfoParser();

    @Test
    void parse_Success() {
        // given
        String ftpConn = """
                {
                  "host": "localhost",
                  "port": 21,
                  "username": "user",
                  "password": "password",
                  "remoteDir": "/upload"
                }
                """;

        // when
        FtpConnectionInfo result = parser.parse(ftpConn);

        // then
        assertThat(result.host()).isEqualTo("localhost");
        assertThat(result.port()).isEqualTo(21);
        assertThat(result.username()).isEqualTo("user");
        assertThat(result.password()).isEqualTo("password");
        assertThat(result.remoteDir()).isEqualTo("/upload");
    }

    @Test
    void parse_Success_DefaultRemoteDir() {
        // given
        String ftpConn = """
                {
                  "host": "localhost",
                  "port": 21,
                  "username": "user",
                  "password": "password"
                }
                """;

        // when
        FtpConnectionInfo result = parser.parse(ftpConn);

        // then
        assertThat(result.remoteDir()).isEqualTo("/");
    }

    @Test
    void parse_Fail_InvalidJson() {
        // given
        String ftpConn = "invalid-json";

        // when & then
        assertThatThrownBy(() -> parser.parse(ftpConn))
                .isInstanceOf(CustomException.class)
                .hasMessage(ErrorCode.FTP_CONNECTION_INFO_PARSE_ERROR.getMessage());
    }
}
