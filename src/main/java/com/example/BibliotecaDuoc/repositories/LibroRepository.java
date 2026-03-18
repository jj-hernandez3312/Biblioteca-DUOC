package com.example.BibliotecaDuoc.repositories;

import com.example.BibliotecaDuoc.models.Libro;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository

public class LibroRepository {

    //Lista de Libros
    private List<Libro> listaLibros = new ArrayList<>();

    //Obtener todos los libros;
    public List<Libro> findAll(){
        return this.listaLibros;
    }

    //Obtener libro por ID
    public Libro findById(Long id){
        for(Libro libro : this.listaLibros){
            if(libro.getId() == id) {
                return libro;
            }
        }
        return null;
    }

    //Obtener Libro por Isbn
    public Libro findByIsbn(String isbn){
        for(Libro libro: this.listaLibros){
            if(libro.getIsbn().equals(isbn)){
                return libro;
            }
        }
        return null;
    }

    // Guardar Libro

    public Libro save(Libro lib){
        listaLibros.add(lib);
        return lib;
    }

    // Actualizar

    public Libro update(Libro libro){

        Long id = 0l;
        int posicion = 0;
        for(int i = 0 ; i<this.listaLibros.size();i++){

            if(this.listaLibros.get(i).getId() == libro.getId()){
                id = this.listaLibros.get(i).getId();
                posicion = i;
            }
        }

        this.listaLibros.set(posicion,libro);
        return libro;
    }

    //Borrar

    public void deleteByID(long id){
        Libro libro = this.findById(id);
        if(libro != null){
            this.listaLibros.remove(libro);
        }

    }

}
