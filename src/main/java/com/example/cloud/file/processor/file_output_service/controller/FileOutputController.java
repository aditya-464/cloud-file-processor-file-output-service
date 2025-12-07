package com.example.cloud.file.processor.file_output_service.controller;

import com.example.cloud.file.processor.file_output_service.model.FileProcessed;
import com.example.cloud.file.processor.file_output_service.service.FileOutputService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/output")
public class FileOutputController {

    private final FileOutputService fileOutputService;

    public FileOutputController(FileOutputService fileOutputService){
        this.fileOutputService=fileOutputService;
    }

    @GetMapping("/file")
    public FileProcessed getFileById(@RequestParam("id") Long id) throws Exception{
        return fileOutputService.getFileById(id);
    }

    @GetMapping("/file/all")
    public List<FileProcessed> getAllFiles(){
        return fileOutputService.getAllFiles();
    }
}
