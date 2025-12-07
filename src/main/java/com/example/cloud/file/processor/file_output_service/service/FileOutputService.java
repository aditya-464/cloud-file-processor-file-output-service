package com.example.cloud.file.processor.file_output_service.service;

import com.example.cloud.file.processor.file_output_service.exception.DataNotFoundException;
import com.example.cloud.file.processor.file_output_service.model.FileProcessed;
import com.example.cloud.file.processor.file_output_service.repository.FileProcessedRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FileOutputService {

    private final FileProcessedRepository fileProcessedRepository;

    public FileOutputService(FileProcessedRepository fileProcessedRepository){
        this.fileProcessedRepository = fileProcessedRepository;
    }

    public FileProcessed getFileById(Long id) throws DataNotFoundException{
        return fileProcessedRepository.findById(id).orElseThrow(()->new DataNotFoundException("Data not found for id: "+id));
    }

    public List<FileProcessed> getAllFiles(){
        return fileProcessedRepository.findAll();
    }

}
