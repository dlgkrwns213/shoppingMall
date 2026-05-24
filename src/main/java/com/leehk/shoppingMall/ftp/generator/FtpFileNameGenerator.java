package com.leehk.shoppingMall.ftp.generator;

import com.leehk.shoppingMall.global.config.AssignmentProperties;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Component
@RequiredArgsConstructor
public class FtpFileNameGenerator {

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyyMMddHHmmss");

    private final AssignmentProperties assignmentProperties;

    public String generate() {
        return assignmentProperties.getFilePrefix() +
                assignmentProperties.getApplicantName() + "_" +
                LocalDateTime.now().format(FORMATTER) + ".txt";
    }
}
