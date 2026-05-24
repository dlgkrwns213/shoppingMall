package com.leehk.shoppingMall.inbound.utils;

import com.leehk.shoppingMall.global.config.AesProperties;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Base64;

@Component
@RequiredArgsConstructor
public class AesDecryptor {

    private final AesProperties aesProperties;

    public String decrypt(String base64EncryptedText) {
        try {
            byte[] encryptedBytes = Base64.getDecoder().decode(base64EncryptedText);
            byte[] key = createAes128Key(aesProperties.getKeyText());

            Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
            cipher.init(Cipher.DECRYPT_MODE, new SecretKeySpec(key, "AES"));

            byte[] plainBytes = cipher.doFinal(encryptedBytes);

            return new String(plainBytes, StandardCharsets.UTF_8);
        } catch (Exception e) {
            throw new IllegalStateException("접속 정보 복호화 실패", e);
        }
    }

    private byte[] createAes128Key(String aes128KeyText) throws Exception {
        MessageDigest sha1 = MessageDigest.getInstance("SHA-1");
        byte[] hash = sha1.digest(aes128KeyText.getBytes(StandardCharsets.UTF_8));

        return Arrays.copyOf(hash, 16);
    }
}
