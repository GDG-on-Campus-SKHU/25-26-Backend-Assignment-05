package com.gdg.oauthgoogleloginexample.exception;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

@Getter
@RequiredArgsConstructor
public enum CustomErrorCode {
    ACCOUNT_NOT_FOUND_EXCEPTION(HttpStatus.NOT_FOUND, "계좌를 조회할 수 없습니다."),
    USER_NOT_FOUND_EXCEPTION(HttpStatus.NOT_FOUND, "사용자를 찾을 수 없습니다."),
    GOOGLE_ACCESS_TOKEN_FETCH_FAILED(HttpStatus.BAD_REQUEST, "구글 Access Token을 가져오는데 실패했습니다."),
    EMAIL_NOT_AUTHORIZED(HttpStatus.FORBIDDEN, "사용자가 인증되지 않았습니다."),
    GOOGLE_USER_INFO_FETCH_FAILED(HttpStatus.BAD_REQUEST, "구글 사용자 정보를 가져오는데 실패했습니다."),
    USER_NOT_FOUND(HttpStatus.NOT_FOUND, "유저를 찾을 수 없습니다."),
    TOKEN_AUTH_NOT_FOUND(HttpStatus.UNAUTHORIZED, "권한 정보가 없는 토큰입니다.");

    private final HttpStatus status;
    private final String message;
}
