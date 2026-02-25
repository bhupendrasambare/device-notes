/**
 * author @bhupendrasambare
 * Date   :25/02/26
 * Time   :8:43 pm
 * Project:notes
 **/
package com.application.notes.service.impl;

import com.application.notes.dto.CreateNoteRequest;
import com.application.notes.dto.DeviceNoteResponse;
import com.application.notes.entity.DeviceNote;
import com.application.notes.repository.DeviceNoteRepository;
import com.application.notes.service.DeviceNoteService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class DeviceNoteServiceImpl implements DeviceNoteService {

    private final DeviceNoteRepository repository;

    @Override
    @Transactional
    public DeviceNoteResponse createNote(Long deviceId, String username, CreateNoteRequest request) {

        DeviceNote note = repository.save(
                DeviceNote.builder()
                        .deviceId(deviceId)
                        .note(request.getNote())
                        .createdBy(username)
                        .build()
        );

        log.info("Note created successfully. noteId={}, deviceId={}", note.getId(), deviceId);

        return map(note);
    }

    @Override
    public List<DeviceNoteResponse> listNotes(Long deviceId, Integer limit) {

        return repository
                .findByDeviceIdOrderByCreatedAtDesc(deviceId, PageRequest.of(0, limit))
                .stream()
                .map(this::map)
                .toList();
    }

    private DeviceNoteResponse map(DeviceNote note) {
        return DeviceNoteResponse.builder()
                .id(note.getId())
                .deviceId(note.getDeviceId())
                .note(note.getNote())
                .createdAt(note.getCreatedAt())
                .createdBy(note.getCreatedBy())
                .build();
    }
}
