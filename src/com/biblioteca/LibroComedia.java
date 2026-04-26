package com.biblioteca;

public class LibroComedia extends Libro {
    private String tipoHumor;

    public LibroComedia(String autor, int numeroPaginas, String isbn, String tipoHumor) {
        super(autor, numeroPaginas, isbn);
        this.tipoHumor = tipoHumor;
    }

    public String getTipoHumor() {
        return tipoHumor;
    }

    @Override
    public String getTipo() {
        return "Comedia";
    }

    @Override
    public String toString() {
        return super.toString() + " | Tipo de humor: " + tipoHumor;
    }
}
