package com.biblioteca;

public class LibroPoliciaca extends Libro {
    private Trama trama;
    private String personaje;

    public LibroPoliciaca(String autor, int numeroPaginas, String isbn, Trama trama, String personaje) {
        super(autor, numeroPaginas, isbn);
        this.trama = trama;
        this.personaje = personaje;
    }

    public Trama getTrama() {
        return trama;
    }

    public String getPersonaje() {
        return personaje;
    }

    @Override
    public String getTipo() {
        return "Policiaca";
    }

    @Override
    public String toString() {
        return super.toString() + " | Trama: " + trama + " | Personaje: " + personaje;
    }
}
