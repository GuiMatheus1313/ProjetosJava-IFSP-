package com.example.bucketTest;

import com.example.bucketTest.configuration.OsClientConfiguration;
import com.oracle.bmc.objectstorage.model.CreatePreauthenticatedRequestDetails;
import com.oracle.bmc.objectstorage.requests.CreatePreauthenticatedRequestRequest;
import com.oracle.bmc.objectstorage.requests.PutObjectRequest;
import com.oracle.bmc.objectstorage.responses.CreatePreauthenticatedRequestResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;

import java.util.Date;
import java.util.List;
import java.util.UUID;

@Service
public class  PessoaService {
    @Autowired
    private PessoaRepo pessoaRepo;

    String bucketName = "demobucket";

    /*  you can find namespace in your bucket details page under
    Bucket information in OCI console */
    String namespaceName = "grld2biqf5dg";

    @Autowired
    private OsClientConfiguration configuration;



    public List<Pessoa> findAll() {
        return pessoaRepo.findAll();
    }

    public Pessoa findById(Long id) {
        return pessoaRepo.findById(id).orElseThrow(() -> new RuntimeException("Pessoa não encontrada"));
    }

    public Pessoa save(Pessoa pessoa) {
        /*
        if (pessoaRepo.existsByCpf(pessoa.getCpf())) {
            throw new RuntimeException("CPF já cadastrado");
        }
        */
        return pessoaRepo.save(pessoa);
    }

    public Pessoa update(Long id, Pessoa pessoaAtualizada) {
        Pessoa pessoa = findById(id);

        pessoa.setNome(pessoaAtualizada.getNome());
        pessoa.setEmail(pessoaAtualizada.getEmail());
        pessoa.setTelefone(pessoaAtualizada.getTelefone());

        return pessoaRepo.save(pessoa);
    }

    public void delete(Long id) {
        Pessoa pessoa = findById(id);
        pessoaRepo.delete(pessoa);
    }

    public String gerarUrlFoto(String pessoaId) throws IOException {
        Pessoa pessoa = pessoaRepo.findByCpf(pessoaId);

        if (pessoa.getFoto() == null) {
            throw new RuntimeException("Pessoa não possui foto cadastrada");
        }

        String objectName = pessoa.getFoto();

        // request para criar URL pré-assinada
        CreatePreauthenticatedRequestDetails details =
                CreatePreauthenticatedRequestDetails.builder()
                        .name("foto-" + pessoaId)
                        .objectName(objectName)
                        .accessType(CreatePreauthenticatedRequestDetails.AccessType.ObjectRead)
                        .timeExpires(new Date(System.currentTimeMillis() + 15 * 60 * 1000)) // expira em 15min
                        .build();

        CreatePreauthenticatedRequestRequest request =
                CreatePreauthenticatedRequestRequest.builder()
                        .namespaceName(namespaceName)
                        .bucketName(bucketName)
                        .createPreauthenticatedRequestDetails(details)
                        .build();

        CreatePreauthenticatedRequestResponse response =
                configuration.getObjectStorage().createPreauthenticatedRequest(request);

        // a URI retornada é relativa -> concatenar com endpoint base do bucket
        return "https://objectstorage.sa-saopaulo-1.oraclecloud.com" + response.getPreauthenticatedRequest().getAccessUri();
    }

    public void uploadBanco(String pessoaId, MultipartFile file) throws Exception {

        Pessoa pessoa = pessoaRepo.findByCpf(pessoaId);
        // gera código único para o nome
        String uniqueCode = UUID.randomUUID().toString();

        // nome final do objeto dentro do bucket
        String objectName = "IMAGENS/Pessoa/" + uniqueCode + "-" + file.getOriginalFilename();

        //String objectName = file.getOriginalFilename();
        InputStream inputStream = file.getInputStream();


        System.out.println("Uploading file: " + objectName + ", size: " + file.getSize());
        //build upload request

        PutObjectRequest putObjectRequest =
                PutObjectRequest.builder()
                        .namespaceName(namespaceName)
                        .bucketName(bucketName)
                        .objectName(objectName)
                        .contentLength(file.getSize())
                        .putObjectBody(inputStream)
                        .build();

        //upload the file

        try {
            configuration.getObjectStorage().putObject(putObjectRequest);
        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }

        pessoa.setFoto(objectName);
        pessoaRepo.save(pessoa);
    }

}
