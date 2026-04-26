package com.biblioteca;

public class Main {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca("Biblioteca Central", "Ana García");

        // Ejemplo de tratamiento de RuntimeException si el catálogo no existe.
        try {
            System.out.println("Intentando consultar catálogo antes de crearlo...");
            System.out.println(biblioteca.consultarNumeroLibrosCatalogo());
        } catch (RuntimeException e) {
            System.out.println("Error: el catálogo todavía no existe en la biblioteca.");
        }

        // 1 y 2. Crear biblioteca y catálogo de 4 libros.
        biblioteca.construirCatalogo(4);

        Libro libro1 = new LibroTerror("Stephen King", 512, "ISBN001", 9);
        Libro libro2 = new LibroComedia("Molière", 220, "ISBN002", "Sátira");
        Libro libro3 = new LibroPoliciaca("Agatha Christie", 300, "ISBN003", Trama.MISTERIO, "Hércules Poirot");
        Libro libro4 = new LibroEnsayo("Yuval Noah Harari", 450, "ISBN004", "Historia");
        Libro libro5 = new LibroTerror("Edgar Allan Poe", 180, "ISBN005", 10);

        // 3. Agregar 5 libros al catálogo. El quinto lanzará excepción porque solo caben 4.
        try {
            biblioteca.agregarLibro(libro1);
            biblioteca.agregarLibro(libro2);
            biblioteca.agregarLibro(libro3);
            biblioteca.agregarLibro(libro4);
            biblioteca.agregarLibro(libro5);
        } catch (CatalogoLlenoException e) {
            System.out.println("Excepción personalizada: " + e.getMessage());
        }

        // 4. Mostrar información de todos los libros.
        biblioteca.mostrarTodosLosLibros();
        System.out.println("\nNúmero de libros en el catálogo: " + biblioteca.consultarNumeroLibrosCatalogo());

        // Buscar libro por ISBN.
        try {
            System.out.println("\nBuscando libro ISBN003:");
            System.out.println(biblioteca.buscarLibro("ISBN003"));
        } catch (LibroNoEncontradoException e) {
            System.out.println("Excepción personalizada: " + e.getMessage());
        }

        // Ejemplo de búsqueda fallida.
        try {
            System.out.println("\nBuscando libro inexistente:");
            System.out.println(biblioteca.buscarLibro("ISBN999"));
        } catch (LibroNoEncontradoException e) {
            System.out.println("Excepción personalizada: " + e.getMessage());
        }

        // 5. Exportar todos los libros del catálogo a libros.obj.
        biblioteca.exportarLibros("libros.obj");
    }
}
