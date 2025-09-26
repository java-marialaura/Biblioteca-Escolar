package br.com.senai.infoa.biblioteca.models;

public class Livros {
    private int livroId;
    private String titulo;
    private String autor;
    private String editora;
    private String genero;
    private Long codigoIdentificador;

    public Livros () {}

    public Livros (String titulo, String autor, String editora, String genero, Long codigoIdentificador){
        this.titulo = titulo;
        this.autor = autor;
        this.editora = editora;
        this.genero = genero;
        this.codigoIdentificador = codigoIdentificador;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getEditora() {
        return editora;
    }

    public void setEditora(String editora) {
        this.editora = editora;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public Long getCodigoIdentificador() {
        return codigoIdentificador;
    }

    public void setCodigoIdentificador(Long codigoIdentificador) {
        this.codigoIdentificador = codigoIdentificador;
    }

    
}
