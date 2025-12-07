package com.govarzea.gestao_time.dto;

import java.time.LocalDate;

public class TimeDTO {
    private Long idTime;
    private String nome;
    private String localizacao;
    private LocalDate fundacao;

    public TimeDTO() {
    }

    public TimeDTO(Long idTime, String nome, String localizacao, LocalDate fundacao) {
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
}
