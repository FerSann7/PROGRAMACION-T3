package com.biblioteca;

public class LibroEnsayo extends Libro {
    private String tema;

    public LibroEnsayo(String autor, int numeroPaginas, String isbn, String tema) {
        super(autor, numeroPaginas, isbn);
        this.tema = tema;
    }

    public String getTema() {
        return tema;
    }

    @Override
    public String getTipo() {
        return "Ensayo";
    }

    @Override
    public String toString() {
        return super.toString() + " | Tema: " + tema;
    }
}
