package com.Gla.encapsulation;

class Cloth extends prod{
    Cloth(int id, String n, double p) {
        super(id, n, p);
    }

    double disc() {
        return getP() * 0.2;
    }
}
