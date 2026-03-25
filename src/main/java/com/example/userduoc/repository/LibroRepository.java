package com.example.userduoc.repository;

import com.example.userduoc.model.Libro;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

public class LibroRepository {

    private List<Libro> listaLibros = new ArrayList<>();

    public List<Libro> obteneLibros(){
        return listaLibros;
    }

    public Libro BuscarPorId(int id) {
        for(Libro libro : listaLibros){
            if (libro.getId() == id){
                return libro;
            }
            
        }
        return null;
    }
    

}
