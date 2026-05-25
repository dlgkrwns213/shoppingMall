package com.leehk.shoppingMall.global.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Getter
@Setter
@ConfigurationProperties(prefix = "inbound")
public class InBoundProperties {

    private String username;

    private String password;
}
