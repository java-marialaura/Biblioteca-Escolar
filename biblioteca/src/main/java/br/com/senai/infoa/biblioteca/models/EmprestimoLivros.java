package br.com.senai.infoa.biblioteca.models;

import java.time.LocalDate;
import java.util.List;

public class EmprestimoLivros {
    private int emprestimoLivrosId;
    private LocalDate dataRetirada;
    private LocalDate dataPrevistaDevolucao;
    private LocalDate dataDevolucao;
    private boolean emprestimoLivro; //Se o emprestimo está ativo ou não
    private boolean pendencia;
    private List<EmprestimoLivros> historicoEmprestimos; //Histórico do usuario

    public EmprestimoLivros () {}

    public EmprestimoLivros (LocalDate dataRetirada, LocalDate dataPrevistaDevolucao, LocalDate dataDevolucao, boolean emprestimoLivro, boolean pendencia){
        this.dataRetirada = dataRetirada;
        this.dataPrevistaDevolucao = dataPrevistaDevolucao ;
        this.dataDevolucao = dataDevolucao;
        this.emprestimoLivro = emprestimoLivro;
        this.pendencia = pendencia;
    }

    public LocalDate getDataRetirada() {
        return dataRetirada;
    }

    public void setDataRetirada(LocalDate dataRetirada) {
        this.dataRetirada = dataRetirada;
    }

    public LocalDate getDataPrevistaDevolucao() {
        return dataPrevistaDevolucao;
    }

    public void setDataPrevistaDevolucao(LocalDate dataPrevistaDevolucao) {
        this.dataPrevistaDevolucao = dataPrevistaDevolucao;
    }

    public LocalDate getDataDevolucao() {
        return dataDevolucao;
    }

    public void setDataDevolucao(LocalDate dataDevolucao) {
        this.dataDevolucao = dataDevolucao;
    }

    public boolean isEmprestimoLivro() {
        return emprestimoLivro;
    }

    public void setEmprestimoLivro(boolean emprestimoLivro) {
        this.emprestimoLivro = emprestimoLivro;
    }

    public boolean isPendencia() {
        return pendencia;
    }

    public void setPendencia(boolean pendencia) {
        this.pendencia = pendencia;
    }

    

    
}
