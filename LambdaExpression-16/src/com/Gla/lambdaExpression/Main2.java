package com.Gla.lambdaExpression;

import java.util.*;

public class Main2 {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Priya","Mahak","Kajal");

        names.stream()
                .map(String::toUpperCase)
                .forEach(System.out::println);
    }
}
