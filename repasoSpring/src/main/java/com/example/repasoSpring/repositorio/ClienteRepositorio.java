package com.example.repasoSpring.repositorio;

import com.example.repasoSpring.modelo.Cliente;
import com.example.repasoSpring.modelo.Coche;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ClienteRepositorio extends JpaRepository<Cliente,Long> {


    List<Cliente> findByCochesColor(String color);

    // aqui se esta pillano la lista del objeto cliente, por lo que se Coches tiene que llamarse igual
    // no Coche, si no dara error
    List<Cliente> findByCochesPrecioGreaterThan(int precio);

    @Query(value = "SELECT c.* " +
            "FROM Cliente c " +
            "JOIN Coche co ON co.cliente_id = c.id " +
            "GROUP BY c.id, c.nombre, c.nif, c.ciudad " +
            "ORDER BY COUNT(*) DESC " +
            "LIMIT 1",
            nativeQuery = true)
    List<Cliente> clienteConMasCoches();

    //Ej6
    Optional<Cliente> findByCochesMatricula(String matricula);
    //Ej7
    Optional<Cliente> findByCochesRevisionListCodigo(String revision);

}