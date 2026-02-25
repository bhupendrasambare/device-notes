/**
 * author @bhupendrasambare
 * Date   :25/02/26
 * Time   :10:11 pm
 * Project:notes
 **/
package com.application.notes.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ApiResponse<T> {

    private String errorCode;
    private String message;
    private T data;
    private boolean success;
}
