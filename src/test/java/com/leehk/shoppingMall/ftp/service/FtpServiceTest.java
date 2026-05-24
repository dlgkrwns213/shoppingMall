package com.leehk.shoppingMall.ftp.service;

import com.leehk.shoppingMall.ftp.client.FtpUploader;
import com.leehk.shoppingMall.ftp.dto.FtpConnectionInfo;
import com.leehk.shoppingMall.ftp.generator.FtpFileContentGenerator;
import com.leehk.shoppingMall.ftp.generator.FtpFileNameGenerator;
import com.leehk.shoppingMall.ftp.parser.FtpConnectionInfoParser;
import com.leehk.shoppingMall.order.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class FtpServiceTest {

    @Mock
    private FtpConnectionInfoParser ftpConnectionInfoParser;

    @Mock
    private FtpFileContentGenerator ftpFileContentGenerator;

    @Mock
    private FtpFileNameGenerator ftpFileNameGenerator;

    @Mock
    private FtpUploader ftpUploader;

    @InjectMocks
    private FtpService ftpService;

    @Test
    void send_Success() {
        // given
        String ftpConn = "ftpConn";
        List<Order> orders = List.of(mock(Order.class));
        FtpConnectionInfo connectionInfo = new FtpConnectionInfo(
                "localhost",
                21,
                "user",
                "password",
                "/upload"
        );

        given(ftpConnectionInfoParser.parse(ftpConn)).willReturn(connectionInfo);
        given(ftpFileNameGenerator.generate()).willReturn("INSPIEN_HONGILDONG_20260525000000.txt");
        given(ftpFileContentGenerator.generate(orders)).willReturn("content");

        // when
        ftpService.send(ftpConn, orders);

        // then
        verify(ftpUploader).upload(
                connectionInfo,
                "INSPIEN_HONGILDONG_20260525000000.txt",
                "content"
        );
    }
}
