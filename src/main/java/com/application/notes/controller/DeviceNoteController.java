/**
 * author @bhupendrasambare
 * Date   :25/02/26
 * Time   :8:44 pm
 * Project:notes
 **/
package com.application.notes.controller;

import com.application.notes.dto.CreateNoteRequest;
import com.application.notes.dto.DeviceNoteResponse;
import com.application.notes.service.DeviceNoteService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/devices")
public class DeviceNoteController {

    private final DeviceNoteService deviceNoteService;

    @PostMapping("/{deviceId}/notes")
    public ResponseEntity<DeviceNoteResponse> createNote(
            @PathVariable Long deviceId,
            @RequestHeader("X-User") String username,
            @Valid @RequestBody CreateNoteRequest request
    ) {
        log.info("Create note request received. deviceId={}, username={}", deviceId, username);
        return ResponseEntity.ok(deviceNoteService.createNote(deviceId, username, request));
    }

    @GetMapping("/{deviceId}/notes")
    public ResponseEntity<List<DeviceNoteResponse>> listNotes(
            @PathVariable Long deviceId,
            @RequestParam(defaultValue = "20")
            @Min(value = 1, message = "Limit must be at least 1")
            @Max(value = 100, message = "Limit must not exceed 100")
            Integer limit
    ) {
        log.info("List notes request received. deviceId={}", deviceId);
        return ResponseEntity.ok(deviceNoteService.listNotes(deviceId, limit));
    }
}
