/**
 * author @bhupendrasambare
 * Date   :25/02/26
 * Time   :8:42 pm
 * Project:notes
 **/
package com.application.notes.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CreateNoteRequest {

    @NotBlank(message = "Note must not be blank")
    @Size(max = 1000, message = "Note must not exceed 1000 characters")
    private String note;
}
