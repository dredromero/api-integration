package com.google.api.integration.drive.config;

import com.google.api.client.googleapis.javanet.GoogleNetHttpTransport;
import com.google.api.client.json.jackson2.JacksonFactory;
import com.google.api.services.drive.Drive;
import com.google.api.services.drive.DriveScopes;
import com.google.auth.http.HttpCredentialsAdapter;
import com.google.auth.oauth2.ServiceAccountCredentials;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.io.FileInputStream;
import java.util.Collections;

@Configuration
public class GoogleDriveConfig {

    @Bean
    public Drive googleDrive() throws Exception {
        FileInputStream keyStream =
                new FileInputStream("src/main/resources/service-account.json");

        return new Drive.Builder(
                GoogleNetHttpTransport.newTrustedTransport(),
                JacksonFactory.getDefaultInstance(),
                new HttpCredentialsAdapter(
                        ServiceAccountCredentials.fromStream(keyStream)
                                .createScoped(Collections.singleton(DriveScopes.DRIVE_FILE))
                ))
                .setApplicationName("SpringBoot Google Drive")
                .build();
    }
}
