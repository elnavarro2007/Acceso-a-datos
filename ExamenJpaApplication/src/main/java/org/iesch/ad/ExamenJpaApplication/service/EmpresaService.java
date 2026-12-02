package org.iesch.ad.ExamenJpaApplication.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.iesch.ad.ExamenJpaApplication.modelo.Departamento;
import org.iesch.ad.ExamenJpaApplication.modelo.Empleado;
import org.iesch.ad.ExamenJpaApplication.repositorio.DepartamentoRepository;
import org.iesch.ad.ExamenJpaApplication.repositorio.EmpleadoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
// si ya he puesto los constructores no es necesario
//@RequiredArgsConstructor
public class EmpresaService {

    private final EmpleadoRepository empleadoRepository;
    private final DepartamentoRepository departamentoRepository;


    public EmpresaService(EmpleadoRepository empleadoRepository, DepartamentoRepository departamentoRepository) {
        this.empleadoRepository = empleadoRepository;
        this.departamentoRepository = departamentoRepository;
    }

    @Transactional
    public void altaEmpleado(String nombre, String puesto, Double salario, Long idDepto) {
        Departamento departamento = departamentoRepository.findById(idDepto).orElseThrow(()-> new IllegalArgumentException("no se ha encontrado empleado")) ;

        Empleado empleado = new Empleado();
        empleado.setNombre(nombre);
        empleado.setPuesto(puesto);
        empleado.setSalario(salario);
        empleadoRepository.save(empleado);

        departamento.addEmpleado(empleado);
        empleadoRepository.save(empleado);

    }

    @Transactional
    public void cambiarDepartamento(Long idEmp, Long idDepto) {
        Empleado empleado = empleadoRepository.findById(idEmp).orElseThrow(() -> new IllegalArgumentException("No existe el empleado"));
        Departamento departamentoNuevo = departamentoRepository.findById(idDepto).orElseThrow(() -> new IllegalArgumentException("No existe el departamento"));

        if (empleado.getDepartamento() != null){
            empleado.getDepartamento().removeEmpleado(empleado);
        }
        departamentoNuevo.addEmpleado(empleado);


    }

    public void borrarDepartamento(Long idDepto) {
        Departamento departamento = departamentoRepository.findById(idDepto).orElseThrow(() -> new IllegalArgumentException("No existe el departamento"));

        if (!departamento.getEmpleados().isEmpty()){
            throw new IllegalStateException("No se puede borrar el departamento pq tiene empleados");
        }else {
            departamentoRepository.delete(departamento);
        }
    }

    public List<Empleado> empleadosSalarioMayor(Double sal) {

        return empleadoRepository.findBySalarioGreaterThan(sal);
    }

    public List<Empleado> empleadosPorDepartamento(String depto) {

        return empleadoRepository.findByDepartamentoNombreIgnoreCase(depto);
    }

    public List<Empleado> listarEmpleadosConDepartamento() {
        return empleadoRepository.findAllConDepartamento();
    }
}
