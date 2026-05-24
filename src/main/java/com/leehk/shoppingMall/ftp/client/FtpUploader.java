package com.leehk.shoppingMall.ftp.client;

import com.leehk.shoppingMall.ftp.dto.FtpConnectionInfo;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.net.ftp.FTPClient;
import org.springframework.stereotype.Component;

import java.io.ByteArrayInputStream;
import java.nio.charset.Charset;

@Slf4j
@Component
public class FtpUploader {

    private static final Charset EUC_KR = Charset.forName("EUC-KR");

    public void upload(FtpConnectionInfo connectionInfo, String fileName, String content) {
        FTPClient ftpClient = new FTPClient();

        try {
            ftpClient.connect(connectionInfo.host(), connectionInfo.port());
            ftpClient.login(connectionInfo.username(), connectionInfo.password());
            ftpClient.enterLocalPassiveMode();
            ftpClient.setFileType(FTPClient.BINARY_FILE_TYPE);

            ftpClient.changeWorkingDirectory(connectionInfo.remoteDir());

            byte[] bytes = content.getBytes(EUC_KR);

            boolean uploaded = ftpClient.storeFile(fileName, new ByteArrayInputStream(bytes));

            if (!uploaded) {
                throw new IllegalStateException("FTP 파일 업로드 실패 replyCode=" + ftpClient.getReplyCode());
            }

            log.info("[FTP_UPLOAD] 파일 업로드 완료 fileName={}", fileName);

        } catch (Exception e) {
            throw new IllegalStateException("FTP 파일 업로드 실패", e);
        } finally {
            try {
                if (ftpClient.isConnected()) {
                    ftpClient.logout();
                    ftpClient.disconnect();
                }
            } catch (Exception ignored) {
            }
        }
    }
}
