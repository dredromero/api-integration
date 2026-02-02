package com.google.api.integration.drive.util;

import com.google.api.client.googleapis.javanet.GoogleNetHttpTransport;
import com.google.api.client.json.jackson2.JacksonFactory;
import com.google.api.services.drive.Drive;
import com.google.auth.http.HttpCredentialsAdapter;
import com.google.auth.oauth2.OAuth2Credentials;

import java.io.IOException;
import java.security.GeneralSecurityException;

public class DriveClientFactory {

    private static final JacksonFactory JSON_FACTORY = JacksonFactory.getDefaultInstance();

    public static Drive createDriveClient(OAuth2Credentials credentials) throws GeneralSecurityException, IOException {
        return new Drive.Builder(
                GoogleNetHttpTransport.newTrustedTransport(),
                JSON_FACTORY,
                new HttpCredentialsAdapter(credentials))
                .setApplicationName("DriveApplication")
                .build();
    }
}
