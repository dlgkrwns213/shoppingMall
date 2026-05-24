package com.leehk.shoppingMall.inbound.utils;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.nio.charset.Charset;
import java.util.Base64;

import static org.assertj.core.api.Assertions.assertThat;

class EucKrBase64DecoderTest {

    @Test
    @DisplayName("성공 - Base64로 인코딩된 EUC-KR XML 문자열을 디코딩한다")
    void decode_Success() {
        // given
        String xml = """
                <HEADER>
                    <USER_ID>USER22</USER_ID>
                    <NAME>홍길동</NAME>
                    <ADDRESS>서울특별시 금천구</ADDRESS>
                    <STATUS>N</STATUS>
                </HEADER>
                """;

        String encodedXml = Base64.getEncoder()
                .encodeToString(xml.getBytes(Charset.forName("EUC-KR")));

        // when
        String result = EucKrBase64Decoder.decode(encodedXml);

        // then
        assertThat(result).isEqualTo(xml);
    }
}