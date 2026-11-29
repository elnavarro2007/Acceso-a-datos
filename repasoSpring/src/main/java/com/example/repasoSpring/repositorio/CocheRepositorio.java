package com.example.repasoSpring.repositorio;

import com.example.repasoSpring.modelo.Cliente;
import com.example.repasoSpring.modelo.Coche;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CocheRepositorio extends JpaRepository<Coche,Long> {


    @Query(value = "select c.* from Coche c " +
            "left join Revision r ON r.coche_id = c.matricula " +
            " GROUP BY c.matricula "+
            "ORDER BY COUNT(*) DESC " +
            "LIMIT 1 ", nativeQuery = true)
    List<Coche> menosRevisiones();
}