/**
 * author @bhupendrasambare
 * Date   :25/02/26
 * Time   :10:11 pm
 * Project:notes
 **/
package com.application.notes.exception;

import lombok.Getter;

@Getter
public enum ErrorCode {

    INVALID_NOTE("ERR_001"),
    NOTE_TOO_LONG("ERR_002"),
    INVALID_LIMIT("ERR_003"),
    MISSING_HEADER("ERR_004");

    private final String code;

    ErrorCode(String code) {
        this.code = code;
    }

}
