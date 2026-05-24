package com.leehk.shoppingMall.ftp.service;

import com.leehk.shoppingMall.ftp.client.FtpUploader;
import com.leehk.shoppingMall.ftp.dto.FtpConnectionInfo;
import com.leehk.shoppingMall.ftp.generator.FtpFileContentGenerator;
import com.leehk.shoppingMall.ftp.generator.FtpFileNameGenerator;
import com.leehk.shoppingMall.ftp.parser.FtpConnectionInfoParser;
import com.leehk.shoppingMall.global.log.MonitoringLog;
import com.leehk.shoppingMall.order.Order;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FtpService {

    private final FtpConnectionInfoParser ftpConnectionInfoParser;
    private final FtpFileContentGenerator ftpFileContentGenerator;
    private final FtpFileNameGenerator ftpFileNameGenerator;
    private final FtpUploader ftpUploader;

    @MonitoringLog("FTP_SEND")
    public void send(String ftpConn, List<Order> orders) {
        FtpConnectionInfo connectionInfo = ftpConnectionInfoParser.parse(ftpConn);
        String fileName = ftpFileNameGenerator.generate();
        String content = ftpFileContentGenerator.generate(orders);

        ftpUploader.upload(
                connectionInfo,
                fileName,
                content
        );
    }
}
