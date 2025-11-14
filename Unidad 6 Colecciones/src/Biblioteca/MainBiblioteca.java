/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Biblioteca;

/**
 *
 * @author rinal
 */
public class MainBiblioteca {
     public static void main(String[] args) {
    Biblioteca biblioteca = new Biblioteca("Biblioteca Central");

        // 2. Crear al menos tres autores
        Autor autor1 = new Autor("A1", "Gabriel García Márquez", "Colombiana");
        Autor autor2 = new Autor("A2", "Julio Cortázar", "Argentina");
        Autor autor3 = new Autor("A3", "Isabel Allende", "Chilena");

        // 3. Agregar 5 libros
        biblioteca.agregarLibro("ISBN001", "Cien años de soledad", 1967, autor1);
        biblioteca.agregarLibro("ISBN002", "Rayuela", 1963, autor2);
        biblioteca.agregarLibro("ISBN003", "La casa de los espíritus", 1982, autor3);
        biblioteca.agregarLibro("ISBN004", "El amor en los tiempos del cólera", 1985, autor1);
        biblioteca.agregarLibro("ISBN005", "Bestiario", 1951, autor2);

        // 4. Listar todos los libros
        System.out.println("Todos los libros:");
        biblioteca.listarLibros();

        // 5. Buscar libro por ISBN
        System.out.println("\n Buscar libro ISBN002:");
        Libro buscado = biblioteca.buscarLibroPorIsbn("ISBN002");
        if (buscado != null) buscado.mostrarInfo();

        // 6. Filtrar por año
        System.out.println("\n Libros publicados en 1985:");
        biblioteca.filtrarLibrosPorAnio(1985);

        // 7. Eliminar libro por ISBN
        biblioteca.eliminarLibro("ISBN005");
        System.out.println("\n️ Libros tras eliminar ISBN005:");
        biblioteca.listarLibros();

        // 8. Mostrar cantidad total de libros
        System.out.println("\n Cantidad total de libros: " + biblioteca.obtenerCantidadLibros());

        // 9. Listar autores disponibles
        System.out.println("\n Autores disponibles:");
        biblioteca.mostrarAutoresDisponibles();
    }
}
