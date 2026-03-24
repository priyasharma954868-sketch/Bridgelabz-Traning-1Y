package com.GLA.Abstraction;

class wallet implements pay {
    public void pay(double amt) {
        System.out.println("Wallet paid " + amt);
    }
}
