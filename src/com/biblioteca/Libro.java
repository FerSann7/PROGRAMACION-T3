package com.biblioteca;

import java.io.Serializable;

public abstract class Libro implements Serializable {
    private String autor;
    private int numeroPaginas;
    private String isbn;

    public Libro(String autor, int numeroPaginas, String isbn) {
        this.autor = autor;
        this.numeroPaginas = numeroPaginas;
        this.isbn = isbn;
    }

    public String getAutor() {
        return autor;
    }

    public int getNumeroPaginas() {
        return numeroPaginas;
    }

    public String getIsbn() {
        return isbn;
    }

    public abstract String getTipo();

    @Override
    public String toString() {
        return "Tipo: " + getTipo() +
                " | Autor: " + autor +
                " | Nº páginas: " + numeroPaginas +
                " | ISBN: " + isbn;
    }
}
