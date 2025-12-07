package com.example.bucketTest;

import com.example.bucketTest.configuration.OsClientConfiguration;
import com.oracle.bmc.objectstorage.ObjectStorage;
import com.oracle.bmc.objectstorage.requests.ListBucketsRequest;
import com.oracle.bmc.objectstorage.responses.ListBucketsResponse;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.io.File;

@SpringBootApplication
public class BucketTestApplication {

	public static void main(String[] args) {
		String path = System.getProperty("user.home") + "/oci/gisleneramos833.pem";
		File file = new File(path);

		try {
			// Inicializa o client usando sua configuração
			OsClientConfiguration config = new OsClientConfiguration();
			ObjectStorage client = config.getObjectStorage();

			String namespace = "grld2biqf5dg"; // seu namespace
			String compartmentId = "ocid1.tenancy.oc1..aaaaaaaad3oz4w4vhffcew3tk6nyq42jf23myk52nzpomy7gyzcre7g33rya"; // OCID do compartment do bucket
			String bucketName = "demobucket";

			// Teste: listar buckets no compartment
			ListBucketsRequest request = ListBucketsRequest.builder()
					.namespaceName(namespace)
					.compartmentId(compartmentId)
					.build();

			ListBucketsResponse response = client.listBuckets(request);
			System.out.println("Buckets disponíveis:");
			response.getItems().forEach(b -> System.out.println("- " + b.getName()));

			// Verifica se o bucket específico existe
			boolean found = response.getItems().stream()
					.anyMatch(b -> b.getName().equals(bucketName));
			System.out.println("Bucket '" + bucketName + "' encontrado? " + found);

		} catch (Exception e) {
			e.printStackTrace();
		}


		if(file.exists()) {
			System.out.println("Arquivo encontrado: " + file.getAbsolutePath());
		} else {
			System.out.println("Arquivo NÃO encontrado: " + file.getAbsolutePath());
		}
		SpringApplication.run(BucketTestApplication.class, args);


}
}
