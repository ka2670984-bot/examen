package com.PARCIAL1.SIS414.service;

import com.PARCIAL1.SIS414.dto.LibroDTO;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class LibroService {

    private final List<LibroDTO> libros = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public LibroService() {
        libros.add(new LibroDTO(idGenerator.getAndIncrement(), "Spiderman", "Stsn lee", "978-0132350884", 1962, "Accion"));
        libros.add(new LibroDTO(idGenerator.getAndIncrement(), "Dragon ball", "Akira toriyama", "978-0544003415", 1984, "Accion,Aventura,Fantasía"));
        libros.add(new LibroDTO(idGenerator.getAndIncrement(), "Batman", "Jan Strnad", "978-0307474728", 1939, "Superhéroes"));
        libros.add(new LibroDTO(idGenerator.getAndIncrement(), "Batman", "Jan Strnad", "978-0307474728", 1939, "Superhéroes"));
    }

    public List<LibroDTO> getAll() {
        return libros;
    }

    public LibroDTO getById(Long id) {
        return libros.stream()
                .filter(l -> l.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public LibroDTO create(LibroDTO libro) {
        libro.setId(idGenerator.getAndIncrement());
        libros.add(libro);
        return libro;
    }

    public LibroDTO update(Long id, LibroDTO updated) {
        for (int i = 0; i < libros.size(); i++) {
            if (libros.get(i).getId().equals(id)) {
                updated.setId(id);
                libros.set(i, updated);
                return updated;
            }
        }
        return null;
    }

    public boolean delete(Long id) {
        return libros.removeIf(l -> l.getId().equals(id));
    }
}
