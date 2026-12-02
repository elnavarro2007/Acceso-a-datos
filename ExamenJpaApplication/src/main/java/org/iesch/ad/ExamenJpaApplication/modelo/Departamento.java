package org.iesch.ad.ExamenJpaApplication.modelo;


import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter

@AllArgsConstructor
@NoArgsConstructor


public class Departamento {
    // id, nombre, ubicacion

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String nombre;
    private String ubicacion;
    //Persist para poder borrar departamento sin borrar al empleado
    @OneToMany(mappedBy = "departamento", cascade = {CascadeType.PERSIST,CascadeType.MERGE})

    private List<Empleado> empleados = new ArrayList<>();

    @Override
    public String toString() {
        return "Departamento{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", ubicacion='" + ubicacion + '\'' +
                // el helper
                ", empleados=" + empleados.size() +
                '}';
    }
    public void addEmpleado (Empleado empleado){
        empleados.add(empleado);
        empleado.setDepartamento(this);
    }
    public void removeEmpleado(Empleado empleado){
        empleados.remove(empleado);
        empleado.setDepartamento(null);
    }
}
