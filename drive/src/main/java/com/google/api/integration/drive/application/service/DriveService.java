package com.google.api.integration.drive.application.service;

import com.google.api.integration.drive.application.port.in.DriveUseCase;
import com.google.api.integration.drive.application.port.out.DrivePort;
import com.google.api.integration.drive.domain.model.DriveFile;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * Application service for Google Drive operations.
 */
@Service
public class DriveService implements DriveUseCase {

    private final DrivePort drivePort;

    public DriveService(DrivePort drivePort) {
        this.drivePort = drivePort;
    }

    public String upload(MultipartFile file) throws Exception {
        // business rules could go here
        return drivePort.upload(file);
    }

    public byte[] download(String fileId) throws Exception {
        return drivePort.download(fileId);
    }

    public String createFolder(String name, String parentFolderId) throws Exception {
        return drivePort.createFolder(name, parentFolderId);
    }

    public List<DriveFile> listFiles(String folderId) throws Exception {
        return drivePort.listFiles(folderId);
    }

}
