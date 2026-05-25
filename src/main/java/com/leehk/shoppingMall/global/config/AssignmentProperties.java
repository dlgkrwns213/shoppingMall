package com.leehk.shoppingMall.global.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Getter
@Setter
@ConfigurationProperties(prefix = "assignment")
public class AssignmentProperties {

    private String applicantName;

    private String applicantPhoneNumber;

    private String applicantEmail;

    private String filePrefix;
}