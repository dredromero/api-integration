package com.google.api.integration.drive.adapter.in.web;

import com.google.api.integration.drive.application.service.DriveService;
import com.google.api.integration.drive.domain.model.DriveFile;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

import java.util.List;

/**
 * REST controller for Google Drive operations.
 */
@RestController
@RequestMapping("/drive")
@Tag(name = "Drive", description = "Drive operations")
public class DriveController {

    private final DriveService driveService;

    public DriveController(DriveService driveService) {
        this.driveService = driveService;
    }

    @PostMapping("/upload")
    @Operation(summary = "Upload a file")
    public ResponseEntity<String> upload(@RequestParam("file") MultipartFile file) throws Exception {
        String fileId = driveService.upload(file);
        return ResponseEntity.ok(fileId);
    }

    @GetMapping("/download/{fileId}")
    @Operation(summary = "Download a file by ID")
    public ResponseEntity<ByteArrayResource> download(@PathVariable String fileId) throws Exception {
        byte[] data = driveService.download(fileId);

        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=file")
                .body(new ByteArrayResource(data));
    }

    @PostMapping("/folder")
    @Operation(summary = "Create a folder")
    public String createFolder(
            @RequestParam String name,
            @RequestParam(required = false) String parentFolderId) throws Exception {

        return driveService.createFolder(name, parentFolderId);
    }

    @GetMapping("/list")
    @Operation(summary = "List files in a folder")
    public List<DriveFile> listFiles(
            @RequestParam(required = false) String folderId) throws Exception {

        return driveService.listFiles(folderId);
    }
}
