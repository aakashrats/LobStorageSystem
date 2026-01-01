package com.example.LobStorageSystem.service;

import com.example.LobStorageSystem.repository.FileRecordRepository;
import org.springframework.beans.factory.annotation.Autowired;



import com.example.LobStorageSystem.entity.FileRecord;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.nio.file.Files;
import java.nio.file.Path;

    @Service
    @RequiredArgsConstructor
    public class FileStorageServiceImpl implements FileStorageService {
        @Autowired
        private  FileRecordRepository fileRecordRepository;

        @Override
        public Long storeFileAndImage(String textFilePath, String imageFilePath) {

            try {
                System.out.println("Reading files from disk...");

                String textData = Files.readString(Path.of(textFilePath));
                byte[] imageData = Files.readAllBytes(Path.of(imageFilePath));

                FileRecord record = FileRecord.builder()
                        .fileName("Stored File Record")
                        .fileText(textData)
                        .fileImage(imageData)
                        .build();

                FileRecord saved = fileRecordRepository.save(record);

                System.out.println("Data saved successfully with ID: " + saved.getId());
                return saved.getId();

            } catch (Exception e) {
                throw new RuntimeException("Error storing LOB data", e);
            }
        }

//        @Override
//        public void retrieveAndWriteToDisk(Long id,
//                                           String outputTextPath,
//                                           String outputImagePath) {
//
//            try {
//                System.out.println("Retrieving record with ID " + id + "...");
//
//                FileRecord record = fileRecordRepository.findById(id)
//                        .orElseThrow(() -> new RuntimeException("Record not found"));
//
//                Files.writeString(Path.of(outputTextPath), record.getFileText());
//                Files.write(Path.of(outputImagePath), record.getFileImage());
//
//                System.out.println("Output files written successfully:");
//                System.out.println("-> Text File: " + outputTextPath);
//                System.out.println("-> Image File: " + outputImagePath);
//
//            } catch (Exception e) {
//                throw new RuntimeException("Error retrieving LOB data", e);
//            }
        }



