package com.leehk.shoppingMall.inbound.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record FtpConnResponse(
        @JsonProperty("URL")
        String url,

        @JsonProperty("PORT")
        String port,

        @JsonProperty("ID")
        String id,

        @JsonProperty("PASSWORD")
        String password,

        @JsonProperty("PATH")
        String path
) {
}
