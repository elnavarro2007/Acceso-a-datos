package com.example.bloque2Ej3.repositorio;

import com.example.bloque2Ej3.modelo.Asignatura;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AsignaturaRepositorio extends JpaRepository<Asignatura,Long> {

}
