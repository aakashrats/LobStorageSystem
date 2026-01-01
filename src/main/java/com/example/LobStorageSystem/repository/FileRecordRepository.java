package com.example.LobStorageSystem.repository;

import com.example.LobStorageSystem.entity.FileRecord;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FileRecordRepository extends JpaRepository<FileRecord, Long> {
}
