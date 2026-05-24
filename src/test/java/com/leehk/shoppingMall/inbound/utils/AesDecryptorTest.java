package com.leehk.shoppingMall.inbound.utils;

import com.leehk.shoppingMall.global.config.AesProperties;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Base64;

import static org.assertj.core.api.Assertions.assertThat;

class AesDecryptorTest {

    @Test
    @DisplayName("성공 - AES128 ECB 방식으로 암호화된 문자열을 복호화한다")
    void decrypt_Success() throws Exception {
        // given
        String keyText = "010-1234-5678";
        String plainText = "jdbc:mysql://localhost:3306/order_db";

        AesProperties aesProperties = new AesProperties();
        aesProperties.setKeyText(keyText);

        AesDecryptor aesDecryptor = new AesDecryptor(aesProperties);

        String encryptedText = encrypt(plainText, keyText);

        // when
        String result = aesDecryptor.decrypt(encryptedText);

        // then
        assertThat(result).isEqualTo(plainText);
    }

    private String encrypt(String plainText, String keyText) throws Exception {
        byte[] key = createAes128Key(keyText);

        Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
        cipher.init(Cipher.ENCRYPT_MODE, new SecretKeySpec(key, "AES"));

        byte[] encryptedBytes = cipher.doFinal(
                plainText.getBytes(StandardCharsets.UTF_8)
        );

        return Base64.getEncoder().encodeToString(encryptedBytes);
    }

    private byte[] createAes128Key(String keyText) throws Exception {
        MessageDigest sha1 = MessageDigest.getInstance("SHA-1");
        byte[] hash = sha1.digest(keyText.getBytes(StandardCharsets.UTF_8));

        return Arrays.copyOf(hash, 16);
    }
}