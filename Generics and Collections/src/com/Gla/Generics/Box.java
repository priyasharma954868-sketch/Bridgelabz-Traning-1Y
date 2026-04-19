package com.Gla.Generics;

class Box <T> {
    T value;
    void Set(T value) {
        this.value = value;
    }
    T get() {
        return value;
    }

    public static void main(String[] args) {
        Box<Integer> b1 = new Box<>();
        b1.Set(10);
        System.out.println(b1.get());

        Box<String> b2 = new Box<>();
        b2.Set("Hello");
        System.out.println(b2.get());

        Box<Double> b3 = new Box<>();
        b3.Set(5.5);
        System.out.println(b3.get());

    }
}
