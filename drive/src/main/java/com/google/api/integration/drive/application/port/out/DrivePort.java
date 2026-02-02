package com.google.api.integration.drive.application.port.out;

import com.google.api.integration.drive.domain.model.DriveFile;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface DrivePort {
    String upload(MultipartFile file) throws Exception;
    byte[] download(String fileId) throws Exception;

    String createFolder(String folderName, String parentFolderId) throws Exception;

    List<DriveFile> listFiles(String parentFolderId) throws Exception;
}
