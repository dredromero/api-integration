package com.google.api.integration.drive.domain.model;

/**
 * Represents a file on Google Drive.
 */
public class DriveFile {
    private String id;
    private String name;
    private String mimeType;

    public DriveFile(String id, String name, String mimeType) {
        this.id = id;
        this.name = name;
        this.mimeType = mimeType;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getMimeType() { return mimeType; }
}
