package com.google.api.integration.drive.adapter.out.google;

import com.google.api.integration.drive.application.port.out.DrivePort;
import com.google.api.integration.drive.domain.model.DriveFile;
import com.google.api.services.drive.Drive;
import com.google.api.services.drive.model.File;
import com.google.api.services.drive.model.FileList;
import org.springframework.stereotype.Component;

import java.io.ByteArrayOutputStream;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.web.multipart.MultipartFile;
import com.google.api.client.http.FileContent;


/**
 * Google Drive adapter implementation using Google Drive API.
 */
@Component
public class GoogleDriveAdapter implements DrivePort {

    private final Drive drive;

    public GoogleDriveAdapter(Drive drive) {
        this.drive = drive;
    }

    @Override
    public String upload(MultipartFile multipartFile) throws Exception {
        java.io.File tempFile =
                java.io.File.createTempFile("upload-", multipartFile.getOriginalFilename());
        multipartFile.transferTo(tempFile);

        File metadata = new File();
        metadata.setName(multipartFile.getOriginalFilename());

        FileContent content =
                new FileContent(multipartFile.getContentType(), tempFile);

        File uploaded = drive.files()
                .create(metadata, content)
                .setFields("id")
                .execute();

        return uploaded.getId();
    }

    @Override
    public byte[] download(String fileId) throws Exception {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        drive.files().get(fileId).executeMediaAndDownloadTo(outputStream);
        return outputStream.toByteArray();
    }

    @Override
    public String createFolder(String folderName, String parentFolderId) throws Exception {
        File folder = new File();
        folder.setName(folderName);
        folder.setMimeType("application/vnd.google-apps.folder");

        if (parentFolderId != null) {
            folder.setParents(Collections.singletonList(parentFolderId));
        }

        return drive.files()
                .create(folder)
                .setFields("id")
                .execute()
                .getId();
    }

    @Override
    public List<DriveFile> listFiles(String parentFolderId) throws Exception {

        String query = (parentFolderId == null)
                ? "trashed=false"
                : "'" + parentFolderId + "' in parents and trashed=false";

        FileList result = drive.files()
                .list()
                .setQ(query)
                .setFields("files(id,name,mimeType)")
                .execute();

        return result.getFiles()
                .stream()
                .map(f -> new DriveFile(f.getId(), f.getName(), f.getMimeType()))
                .collect(Collectors.toList());
    }
}
