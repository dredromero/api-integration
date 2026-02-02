package com.google.api.integration.drive.application.service;

import com.google.api.integration.drive.application.port.out.DrivePort;
import com.google.api.integration.drive.domain.model.DriveFile;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mock.web.MockMultipartFile;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DriveServiceTest {

    @Mock
    private DrivePort drivePort;

    @InjectMocks
    private DriveService driveService;

    private MockMultipartFile mockFile;

    @BeforeEach
    void setUp() {
        mockFile = new MockMultipartFile(
                "file",
                "test.txt",
                "text/plain",
                "hello world".getBytes()
        );
    }

    // ---------------- UPLOAD ----------------

    @Test
    void shouldUploadFile() throws Exception {
        when(drivePort.upload(mockFile))
                .thenReturn("fileId123");

        String result =
                driveService.upload(mockFile);

        assertEquals("fileId123", result);
        verify(drivePort).upload(mockFile);
    }

    // ---------------- DOWNLOAD ----------------

    @Test
    void shouldDownloadFile() throws Exception {
        byte[] data = "hello".getBytes();

        when(drivePort.download("fileId123"))
                .thenReturn(data);

        byte[] result =
                driveService.download("fileId123");

        assertArrayEquals(data, result);
        verify(drivePort).download("fileId123");
    }

    // ---------------- CREATE FOLDER ----------------

    @Test
    void shouldCreateFolder() throws Exception {
        when(drivePort.createFolder("invoices", null))
                .thenReturn("folderId123");

        String folderId =
                driveService.createFolder("invoices", null);

        assertEquals("folderId123", folderId);
        verify(drivePort).createFolder("invoices", null);
    }

    // ---------------- LIST FILES ----------------

    @Test
    void shouldListFiles() throws Exception {
        List<DriveFile> files = List.of(
                new DriveFile("1", "file1.txt", "text/plain"),
                new DriveFile("2", "file2.pdf", "application/pdf")
        );

        when(drivePort.listFiles("folder123"))
                .thenReturn(files);

        List<DriveFile> result =
                driveService.listFiles("folder123");

        assertEquals(2, result.size());
        assertEquals("file1.txt", result.get(0).getName());
        verify(drivePort).listFiles("folder123");
    }
}

