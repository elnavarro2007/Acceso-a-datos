package com.example.repasoSpring;

import com.example.repasoSpring.repositorio.ClienteRepositorio;
import com.example.repasoSpring.repositorio.CocheRepositorio;
import com.example.repasoSpring.repositorio.RevisionRepositorio;
import com.example.repasoSpring.service.ClienteServicio;
import com.example.repasoSpring.service.CocheServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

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


    }
}
