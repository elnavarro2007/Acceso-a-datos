package com.example.repasoSpring.EjerciciosChorra.List;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Ej3 {
    public static void main(String[] args) {
        List<String> lista = new ArrayList<>(Arrays.asList("hola","caracolas","pollola","corola"));

        System.out.println(devolverCadena(lista));
    }

    public static Integer devolverCadena (List<String> list){
        int i = 0;

        for (String s : list){
            if (s.length() > i){
                i = s.length();
            }
        }

        return i;
    }
}
