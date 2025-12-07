package com.govarzea.gestao_time.configuration;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.FirebaseApp;
import jakarta.annotation.PostConstruct;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

@Configuration
public class FireBaseTest {

    public FireBaseTest() {
        System.out.println(">>> Construtor FireBaseTest chamado");
    }

    @PostConstruct
    public void init() {
        System.out.println("FirebaseTest Configuration loaded!");
    }

    @Bean
    public FirebaseApp firebaseApp() throws IOException {
        String path = System.getProperty("user.home") + "/oci/sms-varzea.json";
        System.out.println("Carregando Firebase JSON de: " + path);

        System.out.println("Firebase Bean path: " + path);
        System.out.println("File exists inside Bean? " + new File(path).exists());

        FileInputStream serviceAccount = new FileInputStream(path);

        FirebaseOptions options = FirebaseOptions.builder()
                .setCredentials(GoogleCredentials.fromStream(serviceAccount))
                .build();

        return FirebaseApp.initializeApp(options);
    }

//    @PostConstruct
//    public void initialize() throws IOException {
//        FileInputStream serviceAccount = new FileInputStream(System.getProperty("user.home") + "/oci/sms-varzea.json");
//
//        FirebaseOptions options = FirebaseOptions.builder()
//                .setCredentials(GoogleCredentials.fromStream(serviceAccount))
//                .build();
//
//        if (FirebaseApp.getApps().isEmpty()) {
//            FirebaseApp.initializeApp(options);
//        }
//    }
}
