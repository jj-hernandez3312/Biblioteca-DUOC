package com.example.BibliotecaDuoc.controllers;


import com.example.BibliotecaDuoc.models.Libro;
import com.example.BibliotecaDuoc.services.LibroService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/libros")
@Validated
public class LibroController {

    private LibroService libroService;

    @GetMapping

    public ResponseEntity<List<Libro>> findAll(){
        List <Libro> libros = this.libroService.getAll();
        return ResponseEntity.status(HttpStatus.OK).body(libros);
    }

    @PostMapping
    public ResponseEntity<Libro> save(@Valid @RequestBody Libro libro){
       return ResponseEntity.status(HttpStatus.CREATED).body(
               this.libroService.save(libro)
       );
    }
}
