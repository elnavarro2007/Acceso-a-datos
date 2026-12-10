package com.example.bloque2Ej3.service;


import com.example.bloque2Ej3.modelo.Asignatura;
import com.example.bloque2Ej3.modelo.Estudiante;
import com.example.bloque2Ej3.repositorio.AsignaturaRepositorio;
import com.example.bloque2Ej3.repositorio.EstudianteRepositorio;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AsignaturaServicio {

    @Autowired
    private AsignaturaRepositorio asignaturaRepositorio;

    @Autowired
    private EstudianteRepositorio estudianteRepositorio;

    @Transactional
    public Estudiante crearEstudiante(String nombre, String s) {
        Estudiante estudiante = Estudiante.builder().nombre(nombre).correo(s).build();

        return estudianteRepositorio.save(estudiante);

    }
    @Transactional
    public Asignatura crearAsignatura(String s) {
        
        Asignatura asignatura = Asignatura.builder().nombre(s).build();
        
        return asignaturaRepositorio.save(asignatura);
    }

    @Transactional
    public void matricular(Long estudiante, Long asignatura) {
        Asignatura asignatura1 = asignaturaRepositorio.findById(asignatura).orElseThrow(() -> new IllegalArgumentException("No se ha encontrado la asignatura"));
        Estudiante estudiante1 = estudianteRepositorio.findById(estudiante).orElseThrow(() -> new IllegalArgumentException("No se ha encontrado el estudiante"));

        asignatura1.getEstudiante().add(estudiante1);
        estudiante1.getAsignaturas().add(asignatura1);

        estudianteRepositorio.save(estudiante1);
        asignaturaRepositorio.save(asignatura1);
    }

    @Transactional
    public void desmatricular(Long estudiante, Long asignatura) {
        Asignatura asig = asignaturaRepositorio.findById(asignatura).orElseThrow(()->new IllegalArgumentException("Id ["+asignatura+"] de asignatura no encontrado"));
        Estudiante est = estudianteRepositorio.findById(estudiante).orElseThrow(()->new IllegalArgumentException("Id ["+estudiante+"] de estudiante no encontrado"));

        asig.getEstudiante().remove(est);
        est.getAsignaturas().remove(asig);

        estudianteRepositorio.save(est);
        asignaturaRepositorio.save(asig);
    }

    public List<Estudiante> listarEstudiantes() {
        return estudianteRepositorio.findAll();
    }

    public Iterable<Asignatura> listarAsignaturas() {
        return asignaturaRepositorio.findAll();
    }

    public void borrarEstudiante(long l) {
        Estudiante est = estudianteRepositorio.findById(l).orElseThrow(()->new IllegalArgumentException("Id ["+l+"] de estudiante no encontrado"));

        estudianteRepositorio.delete(est);
    }

    public void borrarAsignatura(long l) {
        Asignatura asig = asignaturaRepositorio.findById(l).orElseThrow(()->new IllegalArgumentException("Id ["+l+"] de asignatura no encontrado"));

        asignaturaRepositorio.delete(asig);

    }
}
