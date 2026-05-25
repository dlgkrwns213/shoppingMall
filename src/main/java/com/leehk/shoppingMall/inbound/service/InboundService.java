package com.leehk.shoppingMall.inbound.service;

import com.leehk.shoppingMall.global.config.AssignmentProperties;
import com.leehk.shoppingMall.global.log.MonitoringLog;
import com.leehk.shoppingMall.inbound.client.InBoundClient;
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

        String orderDbConn = aesDecryptor.decrypt(response.orderTbConn());
        String shipmentDbConn = aesDecryptor.decrypt(response.shipmentTbConn());
        String ftpConn = aesDecryptor.decrypt(response.ftpConn());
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
