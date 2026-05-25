package com.leehk.shoppingMall.global.response;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

@Getter
@RequiredArgsConstructor
public enum ErrorCode {

    // 400 Bad Request

    BAD_REQUEST(40000, HttpStatus.BAD_REQUEST, "잘못된 요청입니다."),
    DB_CONNECTION_INFO_PARSE_ERROR(40001, HttpStatus.BAD_REQUEST, "DB 접속 정보 파싱에 실패하였습니다."),
    FTP_CONNECTION_INFO_PARSE_ERROR(40002, HttpStatus.BAD_REQUEST, "FTP 접속 정보 파싱에 실패하였습니다."),
    ORDER_XML_PARSE_ERROR(40003, HttpStatus.BAD_REQUEST, "주문 XML 파싱에 실패하였습니다."),
    ORDER_HEADER_NOT_FOUND(40004, HttpStatus.BAD_REQUEST, "주문 상품에 매칭되는 주문 헤더가 없습니다."),
    INVALID_ORDER_STATUS(40005, HttpStatus.BAD_REQUEST, "올바르지 않은 주문 상태입니다."),

    // 401 Unauthorized

    UNAUTHORIZED(40100, HttpStatus.UNAUTHORIZED, "인증이 필요합니다."),

    // 403 Forbidden

    FORBIDDEN(40300, HttpStatus.FORBIDDEN, "권한이 없습니다."),

    // 404 Not Found
    NOT_FOUND(40400, HttpStatus.NOT_FOUND, "찾을 수 없습니다."),

    // 409 Conflict

    DUPLICATE_USER(40901, HttpStatus.CONFLICT, "이미 존재하는 유저입니다."),

    // 500 Internal Server Error

    INTERNAL_SERVER_ERROR(50000, HttpStatus.INTERNAL_SERVER_ERROR, "서버 에러가 발생하였습니다."),

    // 502 BAD

    BAD_GATEWAY(50200, HttpStatus.BAD_GATEWAY, "외부 API 호출 중 오류가 발생하였습니다.");

    private final int code;
    private final HttpStatus httpStatus;
    private final String message;
}
