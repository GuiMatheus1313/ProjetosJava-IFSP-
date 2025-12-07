package com.govarzea.gestao_time;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.io.File;

@SpringBootApplication(scanBasePackages = "com.govarzea.gestao_time")
public class GestaoTimeApplication {

	public static void main(String[] args) {
		String path = System.getProperty("user.home") + "/oci/sms-varzea.json";
		File file = new File(path);

		if(file.exists()) {
			System.out.println("SMS file encontrado: " + file.getAbsolutePath());
		} else {
			System.out.println("SMS file NÃO encontrado: " + file.getAbsolutePath());
		}
		//System.out.println("Firebase key path: " + System.getProperty("user.home") + "/oci/sms-varzea.json");
		SpringApplication.run(GestaoTimeApplication.class, args);
	}

}
