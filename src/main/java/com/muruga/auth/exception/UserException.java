package com.muruga.auth.exception;

import com.muruga.auth.utils.ErrorCodes;

public class UserException extends RuntimeException {
    public final ErrorCodes detail;

    public UserException(ErrorCodes detail) {
        super(detail.getDescription());
        this.detail = detail;
    }
}
