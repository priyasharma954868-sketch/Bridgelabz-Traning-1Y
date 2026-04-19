package com.Gla.Generics;

class Pair<T,U> {
    T first;
    U second;
    Pair(T first, U second) {
        this.first = first;
        this.second = second;
    }
    T getFirst() {
        return first;
    }
    U getSecond() {
        return second;
    }

    public static void main(String[] args) {
        Pair<String,Integer> p = new Pair<>("Golu",20);
        System.out.println(p.getFirst());
        System.out.println(p.getSecond());
    }
}
