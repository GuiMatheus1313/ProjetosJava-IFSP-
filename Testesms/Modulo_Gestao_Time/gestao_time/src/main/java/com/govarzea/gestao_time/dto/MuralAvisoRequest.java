package com.govarzea.gestao_time.dto;

import jakarta.persistence.Column;

import java.time.LocalDateTime;

public class MuralAvisoRequest {

    private String titulo;

    private String conteudo;

    private Long idTime;

    public MuralAvisoRequest() {
    }

    public MuralAvisoRequest(String titulo, String conteudo, Long idTime) {
        this.titulo = titulo;
        this.conteudo = conteudo;
        this.idTime = idTime;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getConteudo() {
        return conteudo;
    }

    public void setConteudo(String conteudo) {
        this.conteudo = conteudo;
    }

    public Long getIdTime() {
        return idTime;
    }

    public void setIdTime(Long idTime) {
        this.idTime = idTime;
    }
}
