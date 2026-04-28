package com.resumeupload.api.controller;

import com.resumeupload.api.dto.ResumeResponse;
import com.resumeupload.api.service.ResumeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/resumes")
public class ResumeController {
    @Autowired
    private  ResumeService resumeService;


    @PostMapping("/upload")
    public ResponseEntity<ResumeResponse> uploadResume(@RequestParam("file") MultipartFile file) {

        ResumeResponse response = resumeService.uploadResume(file);

        return ResponseEntity.ok(response);
    }
}