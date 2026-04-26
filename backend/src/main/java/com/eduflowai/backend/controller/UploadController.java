package com.eduflow.controller;

import com.eduflow.model.Task;
import com.eduflow.model.Upload;
import com.eduflow.repository.TaskRepository;
import com.eduflow.repository.UploadRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@RestController
@RequestMapping("/api/upload")
@CrossOrigin(origins = "http://localhost:3000")
public class UploadController {
    
    @Autowired
    private TaskRepository taskRepository;
    
    @Autowired
    private UploadRepository uploadRepository;
    
    private final String UPLOAD_DIR = "uploads/";
    
    @PostMapping("/screenshot")
    public ResponseEntity<?> uploadScreenshot(
            @RequestParam Long taskId,
            @RequestParam("file") MultipartFile file) {
        
        try {
            Task task = taskRepository.findById(taskId).orElse(null);
            if (task == null) {
                return ResponseEntity.badRequest().body("Task not found");
            }
            
            // Create upload directory if not exists
            Path uploadPath = Paths.get(UPLOAD_DIR);
            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }
            
            // Generate unique filename
            String filename = UUID.randomUUID().toString() + "_" + file.getOriginalFilename();
            Path filePath = uploadPath.resolve(filename);
            Files.copy(file.getInputStream(), filePath);
            
            // Save upload record
            Upload upload = new Upload();
            upload.setTask(task);
            upload.setFileUrl("/uploads/" + filename);
            uploadRepository.save(upload);
            
            return ResponseEntity.ok(Map.of("message", "Upload successful", "fileUrl", upload.getFileUrl()));
            
        } catch (IOException e) {
            return ResponseEntity.internalServerError().body("Error uploading file");
        }
    }
}