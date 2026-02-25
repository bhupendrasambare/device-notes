/**
 * author @bhupendrasambare
 * Date   :25/02/26
 * Time   :8:42 pm
 * Project:notes
 **/
package com.application.notes.service;

import com.application.notes.dto.CreateNoteRequest;
import com.application.notes.dto.DeviceNoteResponse;

import java.util.List;

public interface DeviceNoteService {

    DeviceNoteResponse createNote(Long deviceId, String username, CreateNoteRequest request);

    List<DeviceNoteResponse> listNotes(Long deviceId, Integer limit);
}
