package com.example.bloque2Ej2.service;
import com.example.bloque2Ej2.modelo.Libro;
import com.example.bloque2Ej2.repositorio.LibroRepositorio;
import jakarta.persistence.*;
import lombok.*;


import com.example.bloque2Ej2.modelo.Categoria;
import com.example.bloque2Ej2.repositorio.CategoriaRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class LibroSevicio {

    @Autowired
    CategoriaRepositorio categoriaRepositorio;
    @Autowired
    LibroRepositorio libroRepositorio;

    public Categoria crearCategoria(String s) {
        Categoria categoria = Categoria.builder().categoria(s).build();
        return categoriaRepositorio.save(categoria);
    }

    public Libro crearLibro(String titulo, String autor, long l) {
        Libro libro = Libro.builder().titulo(titulo).autor(autor).categoria(categoriaRepositorio.findById(l).orElseThrow(()->new IllegalArgumentException("No existe la catrgoría "+l))).build();
        return libroRepositorio.save(libro);
    }

    public List<Categoria> listarCategorias() {

        return categoriaRepositorio.findAll();
    }

    public List<Libro> listarLibros(Long aLong) {
        return libroRepositorio.findAllById(Collections.singleton(aLong));
    }

    public Libro cambiarCategoria(Long libro, long l) {
        Libro libro1 = libroRepositorio.findById(libro).orElseThrow(() -> new IllegalArgumentException("ssddsd"));
        libro1.setCategoria(categoriaRepositorio.findById(l).orElseThrow(() -> new IllegalArgumentException(" sddf")));

        return libroRepositorio.save(libro1);
    }

    public void borrarLibro(long l) {
        Libro libro = libroRepositorio.findById(l).orElseThrow(()->new IllegalArgumentException("No existe el libro con id "+l));
        libroRepositorio.delete(libro);
    }

    public void borrarCategoria(long l) {
        Categoria categoria = categoriaRepositorio.findById(l).orElseThrow(()->new IllegalArgumentException("No existe el libro con id "+l));
        categoriaRepositorio.delete(categoria);
    }
}
