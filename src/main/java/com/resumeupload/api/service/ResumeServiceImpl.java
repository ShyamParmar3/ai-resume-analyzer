package com.resumeupload.api.service;

import com.resumeupload.api.dto.ResumeResponse;
import com.resumeupload.api.entity.Resume;
import com.resumeupload.api.exceptions.FileIsEmptyException;
import com.resumeupload.api.exceptions.FileStorageException;
import com.resumeupload.api.exceptions.InvalidFileNameException;
import com.resumeupload.api.repository.ResumeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;

@Service
public class ResumeServiceImpl implements ResumeService {

    @Autowired
    private ResumeRepository resumeRepository;

    @Value("${file.upload-dir}") // This annotation is reading values from application.properties
    private String uploadDir;

    @Override
    public ResumeResponse uploadResume(MultipartFile file)
        /*MultipartFile
         is a Spring Boot interface used to receive uploaded files from
         the client (browser/Postman).*/
    {



        if (file == null || file.isEmpty()) {
            throw new FileIsEmptyException("File is empty");
        }

        String originalName = file.getOriginalFilename();
        if (originalName == null || originalName.isEmpty()) {
            throw new InvalidFileNameException("Invalid file name");
        }


        if (!originalName.contains(".")) {
            throw new InvalidFileNameException("File must have an extension");
        }

        String extension = originalName.substring(originalName.lastIndexOf(".") + 1).toLowerCase();

        if (!(extension.equals("pdf") || extension.equals("docx"))) {
            throw new InvalidFileNameException("Only PDF and DOCX files are allowed");
        }
            String uniqueName = System.currentTimeMillis() + "_" + originalName;


            File directory = new File(uploadDir);
            if (!directory.exists()) {
                boolean created = directory.mkdirs();
                if (!created) {
                    throw new FileStorageException("Could not create upload directory");
                }
            }


            String fullPath = uploadDir + File.separator + uniqueName;
        File dest = new File(fullPath);
        try {
       file.transferTo(dest);
       } catch (IOException e) {
         throw new FileStorageException("File upload failed: " + e.getMessage());
           }


            Resume resume = new Resume();
            resume.setFileName(uniqueName);
            resume.setFilePath(dest.getAbsolutePath());
            resume.setUploadTime(LocalDateTime.now());

            Resume savedResume = resumeRepository.save(resume);


            ResumeResponse response = new ResumeResponse();
            response.setId(savedResume.getId());
            response.setFileName(savedResume.getFileName());
            response.setFilePath(savedResume.getFilePath());
            response.setUploadTime(savedResume.getUploadTime());

            return response;
        }
    }
