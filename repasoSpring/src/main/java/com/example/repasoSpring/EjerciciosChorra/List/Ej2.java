package com.example.repasoSpring.EjerciciosChorra.List;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Ej2 {
    public static void main(String[] args) {
        List<Integer> lista = new ArrayList<>(Arrays.asList(1,23,44,54,56,77,89,80,12,122));
        System.out.println(imprimirNums(lista));

    }
    public static  List<Integer> imprimirNums(List<Integer> list){
        List<Integer> listaPares = new ArrayList<>();

        for (int i : list){
            if(i % 2 == 0){
                listaPares.add(i);
            }
        }
        return listaPares;
    }

}


