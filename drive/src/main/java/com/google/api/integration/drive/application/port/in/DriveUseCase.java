package com.google.api.integration.drive.application.port.in;

import com.google.api.integration.drive.domain.model.DriveFile;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * Use case interface exposing Drive operations to adapters.
 */
public interface DriveUseCase {

    String upload(MultipartFile multipartFile) throws Exception;

    public byte[] download(String fileId) throws Exception;

    public String createFolder(String name, String parentFolderId) throws Exception;

    public List<DriveFile> listFiles(String folderId) throws Exception;
}
