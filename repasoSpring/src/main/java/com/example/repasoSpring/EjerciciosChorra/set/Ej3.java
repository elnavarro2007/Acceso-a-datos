package com.example.repasoSpring.EjerciciosChorra.set;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class Ej3 {

    public static void main(String[] args) {
        Set<String> set = new HashSet<>(Arrays.asList("hola","hola","hushola"));

        System.out.println(devolverNums(set));

    }

    public static Set<String> devolverNums (Set<String> set){
        Set<String> integerSet = new HashSet<>();

        for (String i : set){
            if (!integerSet.contains(i)){
                integerSet.add(i);
            }
        }
        return  integerSet;
    }
}
