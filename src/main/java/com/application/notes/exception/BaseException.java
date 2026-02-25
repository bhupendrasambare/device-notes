/**
 * author @bhupendrasambare
 * Date   :25/02/26
 * Time   :10:11 pm
 * Project:notes
 **/
package com.application.notes.exception;

import lombok.Getter;

@Getter
public class BaseException extends RuntimeException {

    private final ErrorCode errorCode;

    public BaseException(ErrorCode errorCode, String message) {
        super(message);
        this.errorCode = errorCode;
    }
}
