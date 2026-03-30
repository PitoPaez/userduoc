package com.example.userduoc.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.userduoc.model.Libro;
import com.example.userduoc.repository.LibroRepository;

@Service
public class LibroService {
    @Autowired
    private LibroRepository libroRepository;

    public List<Libro> getLibros() {
        return libroRepository.obteneLibros();
    }

    public Libro saveLibro(Libro libro) {
        return libroRepository.GuardaLibro(libro);
    }

    public Libro getLibroId(int id) {
        return libroRepository.BuscarPorId(id);
    }

    public Libro updateLibro(Libro libro) {
        return libroRepository.ActualLibro(libro);
    }

    public String deleteLibro(int id) {
        libroRepository.EliminarLibro(id);;
        return "producto eliminado";
    }


}
