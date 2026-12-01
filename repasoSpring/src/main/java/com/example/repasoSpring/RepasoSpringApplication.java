package com.example.repasoSpring;

import com.example.repasoSpring.dto.CocheNumRevisionesDTO;
import com.example.repasoSpring.repositorio.ClienteRepositorio;
import com.example.repasoSpring.repositorio.CocheRepositorio;
import com.example.repasoSpring.repositorio.RevisionRepositorio;
import com.example.repasoSpring.service.ClienteServicio;
import com.example.repasoSpring.service.CocheServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
// cambiar el insert por import
@SpringBootApplication
public class RepasoSpringApplication implements CommandLineRunner {
    @Autowired
    private ClienteRepositorio clienteRepositorio;
    @Autowired
    private CocheRepositorio cocheRepositorio;
    @Autowired
    private RevisionRepositorio revisionRepositorio;

    private final ClienteServicio clienteServicio;
    private final CocheServicio cocheServicio;

    public RepasoSpringApplication(ClienteServicio clienteServicio, CocheServicio cocheServicio) {
        this.clienteServicio = clienteServicio;
        this.cocheServicio = cocheServicio;
    }

    public static void main(String[] args) {
        SpringApplication.run(RepasoSpringApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println(clienteServicio.clientePorColor("Maroon"));

        // Ej2
        System.out.println(clienteServicio.clienteporDinero(3000));

        // Ej3
        System.out.println(clienteServicio.clienteMasCoches());

        // Ej4
        System.out.println(cocheServicio.cocheMenosRevisiones());

        //Ej5
        //cocheServicio.numRevisiones().forEach(cocheDTO -> System.out.println("Revisiones : " +cocheDTO.getNumRevisiones() + " Matricula : "+ cocheDTO.getMatricula()));
        for (CocheNumRevisionesDTO cocheDTO : cocheServicio.numRevisiones()){
            System.out.println("Revisiones : " +cocheDTO.getNumRevisiones() + " ------ Matricula : "+ cocheDTO.getMatricula());
        }

        //Ej6
        System.out.println(clienteServicio.cocheDueno("9074-ERP"));
        //Ej7
        System.out.println(clienteServicio.cocheRevisionDueno("1gt4ufR"));

    }
}
