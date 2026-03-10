package com.example.literalura.principal;

import com.example.literalura.model.Autor;
import com.example.literalura.model.Libro;
import com.example.literalura.service.LibroServicio;
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;


@Component
public class principal {
    @Autowired
    private LibroServicio libroServicio;


    private final Scanner teclado = new Scanner(System.in);


    public void muestraElMenu() {
        int opcion = -1;
        do {
            System.out.println("------------");
            System.out.println("Elija la opcion a través de su numero:");
            System.out.println("1- buscar libro por titulo");
            System.out.println("2- listar libros registrados");
            System.out.println("3- listar autores registrados");
            System.out.println("4- listar autores vivos en un determinado año");
            System.out.println("5- listar libros por idioma");
            System.out.println("0 - salir");


            opcion = teclado.nextInt();
            teclado.nextLine(); // Limpiar buffer


            switch (opcion) {
                case 1 -> buscarLibroPorTitulo();
                case 2 -> listarLibrosRegistrados();
                case 3 -> listarAutoresRegistrados();
                case 4 -> listarAutoresVivosEnAnio();
                case 5 -> listarLibrosPorIdioma();
                case 0 -> System.out.println("Cerrando la aplicacion...");
                default -> System.out.println("Opcion invalida.");
            }
        } while (opcion != 0);
    }


    private void buscarLibroPorTitulo() {
        System.out.println("Ingrese el nombre del libro que desea buscar");
        String titulo = teclado.nextLine();
        Optional<Libro> libro = libroServicio.buscarYGuardarLibro(titulo);
        libro.ifPresent(System.out::println);
    }


    private void listarLibrosRegistrados() {
        List<Libro> libros = libroServicio.listarTodosLosLibros();
        if (libros.isEmpty()) {
            System.out.println("No hay libros registrados aun.");
        } else {
            libros.forEach(System.out::println);
        }
    }


    private void listarAutoresRegistrados() {
        List<Autor> autores = libroServicio.listarTodosLosAutores();
        if (autores.isEmpty()) {
            System.out.println("No hay autores registrados aun.");
        } else {
            autores.forEach(System.out::println);
        }
    }


    private void listarAutoresVivosEnAnio() {
        System.out.println("Ingrese el año que desea buscar:");
        Integer anio = teclado.nextInt();
        teclado.nextLine();
        List<Autor> autores = libroServicio.listarAutoresVivosEnAnio(anio);
        if (autores.isEmpty()) {
            System.out.println("No se encontraron autores vivos en " + anio);
        } else {
            autores.forEach(System.out::println);
        }
    }


    private void listarLibrosPorIdioma() {
        System.out.println("Ingrese el idioma (en / es / fr / pt):");
        String idioma = teclado.nextLine();
        List<Libro> libros = libroServicio.listarLibrosPorIdioma(idioma);
        if (libros.isEmpty()) {
            System.out.println("No hay libros en idioma: " + idioma);
        } else {
            libros.forEach(System.out::println);
        }
    }
}


