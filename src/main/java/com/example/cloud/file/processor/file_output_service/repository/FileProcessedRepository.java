package com.example.cloud.file.processor.file_output_service.repository;

import com.example.cloud.file.processor.file_output_service.model.FileProcessed;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface FileProcessedRepository extends JpaRepository<FileProcessed, Long> {

    Optional<FileProcessed> findById(Long id);

}
