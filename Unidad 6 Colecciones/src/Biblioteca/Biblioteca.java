/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Biblioteca;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author rinal
 */
public class Biblioteca {
    
    private String nombre;
    private List<Libro> libros;

    public Biblioteca(String nombre) {
        this.nombre = nombre;
        this.libros = new ArrayList<>();
    }

    // Agregar libro
    public void agregarLibro(String isbn, String titulo, int anioPublicacion, Autor autor) {
        libros.add(new Libro(isbn, titulo, anioPublicacion, autor));
    }

    // Listar todos los libros
    public void listarLibros() {
        if (libros.isEmpty()) {
            System.out.println("No hay libros en la biblioteca.");
        } else {
            libros.forEach(Libro::mostrarInfo);
        }
    }

    // Buscar libro por ISBN
    public Libro buscarLibroPorIsbn(String isbn) {
        return libros.stream()
                .filter(l -> l.getIsbn().equals(isbn))
                .findFirst()
                .orElse(null);
    }

    // Eliminar libro por ISBN
    public void eliminarLibro(String isbn) {
        libros.removeIf(l -> l.getIsbn().equals(isbn));
    }

    // Cantidad de libros
    public int obtenerCantidadLibros() {
        return libros.size();
    }

    // Filtrar por año
    public void filtrarLibrosPorAnio(int anio) {
        libros.stream()
              .filter(l -> l.getAnioPublicacion() == anio)
              .forEach(Libro::mostrarInfo);
    }

    // Mostrar autores disponibles
    public void mostrarAutoresDisponibles() {
        libros.stream()
              .map(Libro::getAutor)
              .distinct()
              .forEach(Autor::mostrarInfo);
    }
}
