package com.example.literalura.service;

import com.example.literalura.model.*;
import com.example.literalura.repository.LibroRepositorio;
import com.example.literalura.repository.AutorRepositorio;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Optional;


@Service
public class LibroServicio {
    @Autowired private Gutendex gutendexServicio;
    @Autowired private ConvierteDatos convierteDatos;
    @Autowired private LibroRepositorio libroRepositorio;
    @Autowired private AutorRepositorio autorRepositorio;


    public Optional<Libro> buscarYGuardarLibro(String titulo) {
        //Verificar si el libro ya existe en la BD
        Optional<Libro> libroExistente =
                libroRepositorio.findByTituloContainingIgnoreCase(titulo);
        if (libroExistente.isPresent()) {
            System.out.println("Libro ya registrado en la base de datos.");
            return libroExistente;
        }


        //Buscar en API
        String json = gutendexServicio.obtenerDatos(
                "?search=" + titulo.replace(" ", "+")
        );
        RespuestaDatos respuesta =
                convierteDatos.obtenerDatos(json, RespuestaDatos.class);


        if (respuesta.resultados() == null || respuesta.resultados().isEmpty()) {
            System.out.println("Libro no encontrado en Gutendex.");
            return Optional.empty();
        }


        // Toma el primer resultado
        DatosLibro datosLibro = respuesta.resultados().get(0);
        Libro libro = new Libro(datosLibro);


        //Obtener o crear el autor
        if (datosLibro.autores() != null && !datosLibro.autores().isEmpty()) {
            DatosAutor datosAutor = datosLibro.autores().get(0);
            Autor autor = autorRepositorio
                    .findByNombreContainingIgnoreCase(datosAutor.nombre())
                    .orElseGet(() -> {
                        Autor nuevoAutor = new Autor(datosAutor);
                        return autorRepositorio.save(nuevoAutor); // guarda primero el autor
                    });
            libro.setAutor(autor);
        }


        // Guardar libro en la BD
        return Optional.of(libroRepositorio.save(libro));
    }


    public List<Libro> listarTodosLosLibros() {
        return libroRepositorio.findAll();
    }


    public List<Autor> listarTodosLosAutores() {
        return autorRepositorio.findAll();
    }


    public List<Autor> listarAutoresVivosEnAnio(Integer anio) {
        return autorRepositorio.buscarAutoresVivosEnAnio(anio);
    }


    public List<Libro> listarLibrosPorIdioma(String idioma) {
        return libroRepositorio.findByIdioma(idioma);
    }
}


