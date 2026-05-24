package com.leehk.shoppingMall.inbound.utils;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.nio.charset.Charset;
import java.util.Base64;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class EucKrBase64Decoder {

    private static final Charset EUC_KR = Charset.forName("EUC-KR");

    public static String decode(String base64EncodedXml) {
        byte[] decodedBytes = Base64.getDecoder().decode(base64EncodedXml);
        return new String(decodedBytes, EUC_KR);
    }
}
