package com.example.repasoSpring.repositorio;

import com.example.repasoSpring.dto.CocheNumRevisionesDTO;
import com.example.repasoSpring.modelo.Coche;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CocheRepositorio extends JpaRepository<Coche,Long> {

    // Ej4
    @Query(value = "select c.* from Coche c " +
            "left join Revision r ON r.coche_id = c.matricula " +
            " GROUP BY c.matricula "+
            "ORDER BY COUNT(*) DESC " +
            "LIMIT 1 ", nativeQuery = true)
    List<Coche> menosRevisiones();

    // Ej5

    @Query(value = "SELECT C.matricula, COUNT(r.codigo) AS numRevisiones from " +
            "Coche C join Revision r ON r.coche_id = C.matricula " +
            "group by c.matricula  ", nativeQuery = true)
    List<CocheNumRevisionesDTO> numRevisiones();


}