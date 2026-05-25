package com.leehk.shoppingMall.global.response;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum SuccessCode {

    // 공통
    OK(20000, "요청이 성공적으로 처리되었습니다."),

    ;
    private final int code;
    private final String message;
}
