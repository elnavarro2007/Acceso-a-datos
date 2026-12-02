package org.iesch.ad.ExamenJpaApplication.repositorio;

import org.iesch.ad.ExamenJpaApplication.modelo.Departamento;
import org.iesch.ad.ExamenJpaApplication.modelo.Empleado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmpleadoRepository extends JpaRepository<Empleado,Long> {


    List<Empleado> findBySalarioGreaterThan(double sal);

    List<Empleado> findByDepartamentoNombreIgnoreCase(String nombre);

    // solucion optima para N+1, se puede usar tambien EntthityGraph
    @Query("SELECT e FROM EMPLEADO e JOIN FETCH e.departamento")
    List<Empleado> findAllConDepartamento();
}
