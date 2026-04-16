package com.PARCIAL1.SIS414.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Objeto que representa un Libro")
public class LibroDTO {

    @Schema(description = "ID único del libro", example = "1")
    private Long id;

    @Schema(description = "Título del libro", example = "Clean Code")
    private String titulo;

    @Schema(description = "Autor del libro", example = "Robert C. Martin")
    private String autor;

    @Schema(description = "ISBN del libro", example = "978-0132350884")
    private String isbn;

    @Schema(description = "Año de publicación", example = "2008")
    private int anio;

    @Schema(description = "Género del libro", example = "Tecnología")
    private String genero;

    // Constructors
    public LibroDTO() {}

    public LibroDTO(Long id, String titulo, String autor, String isbn, int anio, String genero) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        this.anio = anio;
        this.genero = genero;
    }

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }

    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    public int getAnio() { return anio; }
    public void setAnio(int anio) { this.anio = anio; }

    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }
}
