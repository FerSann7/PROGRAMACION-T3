package com.biblioteca;

public class LibroTerror extends Libro {
    private int calificacion;

    public LibroTerror(String autor, int numeroPaginas, String isbn, int calificacion) {
        super(autor, numeroPaginas, isbn);
        this.calificacion = calificacion;
    }

    public int getCalificacion() {
        return calificacion;
    }

    @Override
    public String getTipo() {
        return "Terror";
    }

    @Override
    public String toString() {
        return super.toString() + " | Calificación: " + calificacion;
    }
}
