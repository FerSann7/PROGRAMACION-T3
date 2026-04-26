package com.biblioteca;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.Arrays;

public class Biblioteca {
    private String nombre;
    private String director;
    private Catalogo catalogo;

    public Biblioteca(String nombre, String director) {
        this.nombre = nombre;
        this.director = director;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDirector() {
        return director;
    }

    public void construirCatalogo(int numeroLibros) {
        catalogo = new Catalogo(numeroLibros);
        System.out.println("Catálogo creado con capacidad para " + numeroLibros + " libros.");
    }

    public int consultarNumeroLibrosCatalogo() {
        return catalogo.getNumeroLibrosActuales();
    }

    public void agregarLibro(Libro libro) throws CatalogoLlenoException {
        catalogo.agregarLibro(libro);
    }

    public void sacarLibro(String isbn) throws LibroNoEncontradoException {
        catalogo.eliminarLibro(isbn);
    }

    public Libro buscarLibro(String isbn) throws LibroNoEncontradoException {
        return catalogo.buscarLibro(isbn);
    }

    public void mostrarTodosLosLibros() {
        catalogo.mostrarLibros();
    }

    public void exportarLibros(String nombreFichero) {
        try (ObjectOutputStream salida = new ObjectOutputStream(new FileOutputStream(nombreFichero))) {
            salida.writeObject(catalogo.getLibrosSinNulos());
            System.out.println("Libros exportados correctamente al fichero: " + nombreFichero);
        } catch (IOException e) {
            System.out.println("Error al exportar los libros: " + e.getMessage());
        }
    }

    // Clase anidada: el catálogo pertenece a la biblioteca.
    public class Catalogo {
        private Libro[] libros;
        private int contador;

        public Catalogo(int capacidad) {
            libros = new Libro[capacidad];
            contador = 0;
        }

        public int getNumeroLibrosActuales() {
            return contador;
        }

        public void agregarLibro(Libro libro) throws CatalogoLlenoException {
            if (buscarPorIsbnInterno(libro.getIsbn()) != -1) {
                System.out.println("El libro con ISBN " + libro.getIsbn() + " ya está en el catálogo.");
                return;
            }

            if (contador >= libros.length) {
                throw new CatalogoLlenoException("No hay hueco en el catálogo para meter más libros.");
            }

            libros[contador] = libro;
            contador++;
            System.out.println("Libro agregado: " + libro.getIsbn());
        }

        public Libro buscarLibro(String isbn) throws LibroNoEncontradoException {
            int posicion = buscarPorIsbnInterno(isbn);

            if (posicion == -1) {
                throw new LibroNoEncontradoException("No hay ningún libro con el ISBN " + isbn + " en el catálogo.");
            }

            return libros[posicion];
        }

        public void eliminarLibro(String isbn) throws LibroNoEncontradoException {
            int posicion = buscarPorIsbnInterno(isbn);

            if (posicion == -1) {
                throw new LibroNoEncontradoException("No se puede eliminar: no existe un libro con el ISBN " + isbn + ".");
            }

            for (int i = posicion; i < contador - 1; i++) {
                libros[i] = libros[i + 1];
            }

            libros[contador - 1] = null;
            contador--;
            System.out.println("Libro eliminado correctamente.");
        }

        public void mostrarLibros() {
            if (contador == 0) {
                System.out.println("El catálogo está vacío.");
            } else {
                System.out.println("\n--- LIBROS DEL CATÁLOGO ---");
                for (int i = 0; i < contador; i++) {
                    System.out.println(libros[i]);
                }
            }
        }

        public Libro[] getLibrosSinNulos() {
            return Arrays.copyOf(libros, contador);
        }

        private int buscarPorIsbnInterno(String isbn) {
            for (int i = 0; i < contador; i++) {
                if (libros[i].getIsbn().equalsIgnoreCase(isbn)) {
                    return i;
                }
            }
            return -1;
        }
    }
}
