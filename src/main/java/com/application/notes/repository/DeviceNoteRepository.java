/**
 * author @bhupendrasambare
 * Date   :25/02/26
 * Time   :8:41 pm
 * Project:notes
 **/
package com.application.notes.repository;

import com.application.notes.entity.DeviceNote;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DeviceNoteRepository extends JpaRepository<DeviceNote, String> {

    List<DeviceNote> findByDeviceIdOrderByCreatedAtDesc(Long deviceId, Pageable pageable);


}
