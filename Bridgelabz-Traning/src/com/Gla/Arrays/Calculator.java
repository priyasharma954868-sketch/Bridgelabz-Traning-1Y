package com.Gla.Arrays;

import java.sql.SQLOutput;
import java.util.Scanner;

public class Calculator {
    public int add(int a,int b)
    {
        return a+b;
    }
    public int sub(int a,int b)
    {
            return a-b;
    }
    public int mult(int a,int b)
    {
        return a*b;
    }
    public int div(int a,int b)
    {
        return a/b;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the first number");
        int a=sc.nextInt();
        System.out.println("Enter the second number");
        int b=sc.nextInt();
        Calculator c=new Calculator();

    }
}
