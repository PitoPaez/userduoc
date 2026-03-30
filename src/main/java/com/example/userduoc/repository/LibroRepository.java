package com.example.userduoc.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.example.userduoc.model.Libro;

@Repository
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

    public Libro BuscarPorIsbn(String isbn) {
        for(Libro libro : listaLibros){
            if (libro.getIsbn().equals(isbn)){
                return libro;
            }
            
        }
        return null;
    }
    
    public Libro GuardaLibro(Libro lib){
        listaLibros.add(lib);
        return lib;
    }

    public Libro ActualLibro(Libro lib){
        int id = 0;
        int idPosicion = 0;
        for (int i = 0; i < listaLibros.size(); i++){
            if(listaLibros.get(i).getId() == lib.getId()){
                id = lib.getId();
                idPosicion = i;
            }
        }

        Libro libro1 = new Libro();
        libro1.setId(id);
        libro1.setTitulo(lib.getTitulo());
        libro1.setAutor(lib.getAutor());
        libro1.setFechaPublicacion(lib.getFechaPublicacion());
        libro1.setEditorial(lib.getEditorial());
        libro1.setIsbn(lib.getIsbn());

        listaLibros.set(idPosicion, libro1);
        return libro1;

    }

    public void EliminarLibro(int id){
        Libro libro = BuscarPorId(id);
        if (libro != null){
            listaLibros.remove(libro);
        }
    }



}
