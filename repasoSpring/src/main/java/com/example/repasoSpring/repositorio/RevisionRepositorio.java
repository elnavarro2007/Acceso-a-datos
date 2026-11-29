package com.example.repasoSpring.repositorio;

import com.example.repasoSpring.modelo.Coche;
import com.example.repasoSpring.modelo.Revision;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RevisionRepositorio extends JpaRepository<Revision,Long> {
}