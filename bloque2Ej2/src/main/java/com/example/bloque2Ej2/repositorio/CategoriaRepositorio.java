package com.example.bloque2Ej2.repositorio;

import com.example.bloque2Ej2.modelo.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CategoriaRepositorio extends JpaRepository<Categoria,Long> {


}
