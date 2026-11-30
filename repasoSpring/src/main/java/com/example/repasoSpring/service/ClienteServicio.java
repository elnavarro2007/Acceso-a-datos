package com.example.repasoSpring.service;

import com.example.repasoSpring.modelo.Cliente;
import com.example.repasoSpring.modelo.Coche;
import com.example.repasoSpring.repositorio.ClienteRepositorio;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClienteServicio {

    private final ClienteRepositorio clienteRepositorio;

    public ClienteServicio(ClienteRepositorio clienteRepositorio) {
        this.clienteRepositorio = clienteRepositorio;
    }


    public List<Cliente> clientePorColor(String color) {
        return clienteRepositorio.findByCochesColor(color);
    }

    public List<Cliente> clienteporDinero(int i) {
        return clienteRepositorio.findByCochesPrecioGreaterThan(i);
    }

    public List<Cliente> clienteMasCoches(){
        return clienteRepositorio.clienteConMasCoches();
    }

    public Optional<Cliente> cocheDueno(String s){

        return clienteRepositorio.findByCochesMatricula(s);
    }
    public Optional<Cliente> cocheRevisionDueno(String s){

        return clienteRepositorio.findByCochesRevisionListCodigo(s);
    }
}
