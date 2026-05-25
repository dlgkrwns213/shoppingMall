package com.leehk.shoppingMall.inbound.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record DbConnResponse(
        @JsonProperty("URL")
        String url,

        @JsonProperty("ID")
        String id,

        @JsonProperty("PASSWORD")
        String password,

        @JsonProperty("TABLE")
        String table
) {
}
