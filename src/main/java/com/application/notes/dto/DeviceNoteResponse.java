/**
 * author @bhupendrasambare
 * Date   :25/02/26
 * Time   :8:42 pm
 * Project:notes
 **/
package com.application.notes.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class DeviceNoteResponse {
    private Long id;
    private Long deviceId;
    private String note;
    private LocalDateTime createdAt;
    private String createdBy;
}
