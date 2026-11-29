package com.example.repasoSpring.EjerciciosChorra.set;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class Ej2 {
    public static void main(String[] args) {
        Set<Integer> set = new HashSet<>(Arrays.asList(1,1,2,3,4,5,5,8,0,12,12,13));

        System.out.println(devolverNums(set));
    }


    public static Set<Integer> devolverNums (Set<Integer> set){
        Set<Integer> integerSet = new HashSet<>();

        for (int i : set){
            if (!integerSet.contains(i)){
                integerSet.add(i);
            }
        }
        return  integerSet;
    }
}
