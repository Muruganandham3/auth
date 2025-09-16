package com.muruga.auth.utils;

import lombok.Getter;

@Getter
public enum ErrorCodes {
    FIRST_NAME_REQUIRED(100,ErrorConstant.FIRST_NAME_REQUIRED),
    USER_TYPE_REQUIRED(102,ErrorConstant.USER_TYPE_REQUIRED),
    DAIL_CODE_REQUIRED(103,ErrorConstant.DAIL_CODE_REQUIRED),
    PHONE_NUMBER_REQUIRED(104,ErrorConstant.PHONE_NUMBER_REQUIRED),
    PASSWORD_REQUIRED(105,ErrorConstant.PASSWORD_REQUIRED),
    PASSWORD_MIN_LENGTH(106,ErrorConstant.PASSWORD_MIN_LENGTH),
    INVALID_EMAIL(107,ErrorConstant.INVALID_EMAIL),
    USER_NOT_FOUND(108,ErrorConstant.USER_NOT_FOUND);
    private final int code;
    private final String description;

    ErrorCodes(int code, String description) {
        this.code = code;
        this.description = description;
    }
}
