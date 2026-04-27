package com.Gla.lambdaExpression;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Practice {
    public static void main(String[] args) {
        List<Integer> l1= Arrays.asList(10,20,40,80,60,70,60,90);
        System.out.println("This is my list :- "+l1);
        System.out.println("This is my sorted list :- "+l1);
        Collections.sort(l1);
        Collections.shuffle(l1);
        System.out.println("This is my shuffle list :-"+l1);
        Collections.reverse(l1);
        System.out.println("This is my reverse list :-"+l1);
        Collections.min(l1);
        Collections.max(l1);
        System.out.println("This is my minimum list :-"+l1);
        Collections.sort(l1,Collections.reverseOrder());
        System.out.println("This is my reverse list :-"+l1);
        Collections.sort(l1,Collections.reverseOrder());
        System.out.println("This is my reverse list :-"+l1);
    }
}
