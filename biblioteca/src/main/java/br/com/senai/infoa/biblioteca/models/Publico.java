package br.com.senai.infoa.biblioteca.models;

import java.time.LocalDate;

public class Publico {
    private int publicoId;
    private String nomeCompleto;
    private Integer matricula;
    private String contato;
    private String endereco;
    private LocalDate dataNascimento;

    public Publico () {}

    public Publico (String nomeCompleto, Integer matricula, String contato, String endereco, LocalDate dataNascimento){
        this.nomeCompleto = nomeCompleto;
        this.matricula = matricula;
        this.contato = contato;
        this.endereco = endereco;
        this.dataNascimento = dataNascimento;
    }

    public String getNomeCompleto() {
        return nomeCompleto;
    }

    public void setNomeCompleto(String nomeCompleto) {
        this.nomeCompleto = nomeCompleto;
    }

    public Integer getMatricula() {
        return matricula;
    }

    public void setMatricula(Integer matricula) {
        this.matricula = matricula;
    }

    public String getContato() {
        return contato;
    }

    public void setContato(String contato) {
        this.contato = contato;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(LocalDate dataNascimento) {
        this.dataNascimento = dataNascimento;
    }
    
    
}
