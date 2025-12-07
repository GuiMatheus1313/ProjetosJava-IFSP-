package com.example.bucketTest;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
public class Time {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_time") // corresponde à coluna no MySQL
    private Long idTime;
    private String nome;
    private String localizacao;
    private LocalDate fundacao;
    @Column(name="foto_object_icone")
    private String foto;

    public Time() {
    }

    public Time(Long idTime, String nome, String localizacao, LocalDate fundacao) {
        this.idTime = idTime;
        this.nome = nome;
        this.localizacao = localizacao;
        this.fundacao = fundacao;
    }

    public Long getIdTime() {
        return idTime;
    }

    public void setIdTime(Long idTime) {
        this.idTime = idTime;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getLocalizacao() {
        return localizacao;
    }

    public void setLocalizacao(String localizacao) {
        this.localizacao = localizacao;
    }

    public LocalDate getFundacao() {
        return fundacao;
    }

    public void setFundacao(LocalDate fundacao) {
        this.fundacao = fundacao;
    }

    public String getFoto() {
        return foto;
    }

    public void setFoto(String foto) {
        this.foto = foto;
    }
}
