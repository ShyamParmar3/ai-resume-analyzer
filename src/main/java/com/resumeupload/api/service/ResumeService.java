package com.resumeupload.api.service;

import com.resumeupload.api.dto.ResumeResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;

public interface ResumeService {
    ResumeResponse uploadResume(MultipartFile file);
}
