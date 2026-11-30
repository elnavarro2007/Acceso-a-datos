package com.example.repasoSpring.service;

import com.example.repasoSpring.dto.CocheNumRevisionesDTO;
import com.example.repasoSpring.modelo.Coche;
import com.example.repasoSpring.repositorio.CocheRepositorio;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CocheServicio {
    private final CocheRepositorio cocheRepositorio;

    public CocheServicio(CocheRepositorio cocheRepositorio) {
        this.cocheRepositorio = cocheRepositorio;
    }

    public  List<Coche> cocheMenosRevisiones(){

        return cocheRepositorio.menosRevisiones();
    }

    public List<CocheNumRevisionesDTO> numRevisiones(){

        return cocheRepositorio.numRevisiones();
    }


}
