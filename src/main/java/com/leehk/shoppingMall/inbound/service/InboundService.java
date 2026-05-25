package com.leehk.shoppingMall.inbound.service;

import com.leehk.shoppingMall.global.config.AssignmentProperties;
import com.leehk.shoppingMall.global.log.MonitoringLog;
import com.leehk.shoppingMall.inbound.client.InBoundClient;
import com.leehk.shoppingMall.inbound.dto.DbConnectionResult;
import com.leehk.shoppingMall.inbound.dto.FtpConnectionResult;
import com.leehk.shoppingMall.inbound.dto.InBoundRequest;
import com.leehk.shoppingMall.inbound.dto.InBoundResponse;
import com.leehk.shoppingMall.inbound.dto.InBoundResult;
import com.leehk.shoppingMall.inbound.utils.AesDecryptor;
import com.leehk.shoppingMall.inbound.utils.EucKrBase64Decoder;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class InboundService {

    private final AssignmentProperties assignmentProperties;
    private final InBoundClient inBoundClient;
    private final AesDecryptor aesDecryptor;

    @MonitoringLog("INBOUND_PREPARE")
    public InBoundResult execute() {
        InBoundRequest request = new InBoundRequest(
                assignmentProperties.getApplicantName(),
                assignmentProperties.getApplicantPhoneNumber(),
                assignmentProperties.getApplicantEmail()
        );

        InBoundResponse response = inBoundClient.request(request);

        DbConnectionResult orderDbConn = new DbConnectionResult(
                aesDecryptor.decrypt(response.orderTbConn().url()),
                aesDecryptor.decrypt(response.orderTbConn().id()),
                aesDecryptor.decrypt(response.orderTbConn().password()),
                aesDecryptor.decrypt(response.orderTbConn().table())
        );

        DbConnectionResult shipmentDbConn = new DbConnectionResult(
                aesDecryptor.decrypt(response.shipmentTbConn().url()),
                aesDecryptor.decrypt(response.shipmentTbConn().id()),
                aesDecryptor.decrypt(response.shipmentTbConn().password()),
                aesDecryptor.decrypt(response.shipmentTbConn().table())
        );

        FtpConnectionResult ftpConn = new FtpConnectionResult(
                aesDecryptor.decrypt(response.ftpConn().url()),
                Integer.parseInt(aesDecryptor.decrypt(response.ftpConn().port())),
                aesDecryptor.decrypt(response.ftpConn().id()),
                aesDecryptor.decrypt(response.ftpConn().password()),
                aesDecryptor.decrypt(response.ftpConn().path())
        );

        String sampleXml = EucKrBase64Decoder.decode(response.sampleData());

        log.info("[INBOUND] 모든 데이터 복호화 완료 applicantKey={}", response.applicantKey());

        return new InBoundResult(
                response.applicantKey(),
                orderDbConn,
                shipmentDbConn,
                ftpConn,
                sampleXml
        );
    }
}
