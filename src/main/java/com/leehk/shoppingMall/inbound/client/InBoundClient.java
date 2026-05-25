package com.leehk.shoppingMall.inbound.client;

import com.leehk.shoppingMall.global.config.InBoundProperties;
import com.leehk.shoppingMall.global.log.MonitoringLog;
import com.leehk.shoppingMall.inbound.dto.InBoundRequest;
import com.leehk.shoppingMall.inbound.dto.InBoundResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import tools.jackson.databind.ObjectMapper;

@Slf4j
@Component
@RequiredArgsConstructor
public class InBoundClient {

    private static final String URL =
            "https://inspien.it-cpi002-rt.cfapps.ap10.hana.ondemand.com/http/RecruitingTest";

    private final RestClient restClient;
    private final ObjectMapper objectMapper;
    private final InBoundProperties inBoundProperties;

    @MonitoringLog("INBOUND_API_REQUEST")
    public InBoundResponse request(InBoundRequest request) {
        try {
            String responseBody = restClient.post()
                    .uri(URL)
                    .headers(headers -> headers.setBasicAuth(
                            inBoundProperties.getUsername(),
                            inBoundProperties.getPassword()
                    ))
                    .body(request)
                    .retrieve()
                    .body(String.class);

            log.info("responseBody={}", responseBody);
            return objectMapper.readValue(responseBody, InBoundResponse.class);

        } catch (Exception e) {
            throw new IllegalStateException("정보 요청 실패", e);
        }
    }
}
