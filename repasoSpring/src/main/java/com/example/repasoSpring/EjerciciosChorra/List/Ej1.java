package com.example.repasoSpring.EjerciciosChorra.List;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Ej1 {
    public static void main(String[] args) {
        List<String> lista = new ArrayList<>(Arrays.asList("hola","caracola","pollola","corola"));

        lista.forEach(s -> System.out.println(s));
    }
}
