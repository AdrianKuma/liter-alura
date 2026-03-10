package com.example.literalura.model;

import jakarta.persistence.*;


@Entity
@Table(name = "libros")


public class Libro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(unique = true)
    private String titulo;


    @ManyToOne(cascade = CascadeType.MERGE)
    @JoinColumn(name = "autor_id")
    private Autor autor;


    private String idioma;
    private Double numeroDeDescargas;


    public Libro() {}


    public Libro(DatosLibro datosLibro) {
        this.titulo = datosLibro.titulo();
        this.idioma = datosLibro.idiomas() != null && !datosLibro.idiomas().isEmpty()


                ? datosLibro.idiomas().get(0) : "desconocido";
        this.numeroDeDescargas = datosLibro.numeroDeDescargas();
    }


    public Long getId() { return id; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public Autor getAutor() { return autor; }
    public void setAutor(Autor autor) { this.autor = autor; }
    public String getIdioma() { return idioma; }
    public void setIdioma(String idioma) { this.idioma = idioma; }
    public Double getNumeroDeDescargas() { return numeroDeDescargas; }
    public void setNumeroDeDescargas(Double n) { this.numeroDeDescargas = n; }


    @Override
    public String toString() {
        return "\n----- LIBRO -----\n" +
                " Titulo: " + titulo + "\n" +
                " Autor: " + (autor != null ? autor.getNombre() : "Desconocido") + "\n" +
                " Idioma: " + idioma + "\n" +
                " Numero de descargas: " + numeroDeDescargas + "\n" +
                "-----------------";
    }


}
