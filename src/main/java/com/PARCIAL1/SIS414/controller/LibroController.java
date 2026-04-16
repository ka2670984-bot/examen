package com.PARCIAL1.SIS414.controller;

import com.PARCIAL1.SIS414.dto.LibroDTO;
import com.PARCIAL1.SIS414.service.LibroService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/v1/libros")
@Tag(name = "Libros API v1", description = "CRUD de Libros")
public class LibroController {

    private final LibroService libroService;

    public LibroController(LibroService libroService) {
        this.libroService = libroService;
    }

    // GET ALL
    @Operation(summary = "Obtener todos los libros")
    @ApiResponse(responseCode = "200", description = "Lista de libros",
            content = @Content(array = @ArraySchema(schema = @Schema(implementation = LibroDTO.class))))
    @GetMapping
    public List<LibroDTO> getAll() {
        return libroService.getAll();
    }

    // GET BY ID
    @Operation(summary = "Obtener un libro por ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Libro encontrado",
                    content = @Content(schema = @Schema(implementation = LibroDTO.class))),
            @ApiResponse(responseCode = "404", description = "Libro no encontrado")
    })
    @GetMapping("/{id}")
    public LibroDTO getById(@PathVariable Long id) {
        LibroDTO libro = libroService.getById(id);
        if (libro == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Libro no encontrado con id: " + id);
        }
        return libro;
    }

    // POST
    @Operation(summary = "Crear un nuevo libro")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Libro creado",
                    content = @Content(schema = @Schema(implementation = LibroDTO.class))),
            @ApiResponse(responseCode = "400", description = "Datos inválidos")
    })
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public LibroDTO create(@RequestBody LibroDTO libro) {
        if (libro.getTitulo() == null || libro.getTitulo().isBlank() ||
            libro.getAutor() == null || libro.getAutor().isBlank() ||
            libro.getIsbn() == null || libro.getIsbn().isBlank() ||
            libro.getAnio() <= 0 ||
            libro.getGenero() == null || libro.getGenero().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Datos del libro inválidos");
        }
        return libroService.create(libro);
    }

    // PUT
    @Operation(summary = "Actualizar un libro existente")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Libro actualizado",
                    content = @Content(schema = @Schema(implementation = LibroDTO.class))),
            @ApiResponse(responseCode = "404", description = "Libro no encontrado")
    })
    @PutMapping("/{id}")
    public LibroDTO update(@PathVariable Long id, @RequestBody LibroDTO libro) {
        LibroDTO updated = libroService.update(id, libro);
        if (updated == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Libro no encontrado con id: " + id);
        }
        return updated;
    }

    // DELETE
    @Operation(summary = "Eliminar un libro por ID")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Libro eliminado"),
            @ApiResponse(responseCode = "404", description = "Libro no encontrado")
    })
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        boolean deleted = libroService.delete(id);
        if (!deleted) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Libro no encontrado con id: " + id);
        }
    }
}
