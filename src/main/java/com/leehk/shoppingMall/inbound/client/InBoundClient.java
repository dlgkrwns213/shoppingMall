package com.leehk.shoppingMall.inbound.client;

import com.leehk.shoppingMall.global.config.InBoundProperties;
import com.leehk.shoppingMall.global.log.MonitoringLog;
import com.leehk.shoppingMall.inbound.dto.InBoundRequest;
import com.leehk.shoppingMall.inbound.dto.InBoundResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
@RequiredArgsConstructor
public class InBoundClient {

    private static final String URL =
            "https://inspien.it-cpi002-rt.cfapps.ap10.hana.ondemand.com/http/RecruitingTest";

    private final RestClient restClient;
    private final InBoundProperties inBoundProperties;

    @MonitoringLog("INBOUND_API_REQUEST")
    public InBoundResponse request(InBoundRequest request) {
        return restClient.post()
                .uri(URL)
                .headers(headers -> headers.setBasicAuth(
                        inBoundProperties.getUsername(),
                        inBoundProperties.getPassword()
                ))
                .body(request)
                .retrieve()
                .body(InBoundResponse.class);
    }
}
