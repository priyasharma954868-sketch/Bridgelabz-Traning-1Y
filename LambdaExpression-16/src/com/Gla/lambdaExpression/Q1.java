package com.Gla.lambdaExpression;

public class Q1 {
    public static void main(String[] args) {
        Runnable motion=()->{
            System.out.println("This is the day of light :");
        };
        Runnable time=()->{
            System.out.println("This is the day time :");
        };
        Runnable voice=()->{
            System.out.println("This is the voice commands :");
        };
        Thread t1=new Thread(motion);
        t1.start();
        Thread t2=new Thread(time);
        t2.start();
        Thread t3=new Thread(voice);
        t3.start();

    }
}
