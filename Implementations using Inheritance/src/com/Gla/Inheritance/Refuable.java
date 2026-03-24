package com.Gla.Inheritance;
    interface Refuelable {
        void refuel();
    }

    class Vehicle {
        int maxSpeed;
        String model;

        Vehicle(int maxSpeed, String model) {
            this.maxSpeed = maxSpeed;
            this.model = model;
        }

        void displayInfo() {
            System.out.println("Model: " + model);
            System.out.println("Max Speed: " + maxSpeed);
        }
    }

    class ElectricVehicle extends Vehicle {
        ElectricVehicle(int maxSpeed, String model) {
            super(maxSpeed, model);
        }

        void charge() {
            System.out.println(model + " is charging");
        }
    }

    class PetrolVehicle extends Vehicle implements Refuelable {
        PetrolVehicle(int maxSpeed, String model) {
            super(maxSpeed, model);
        }

        public void refuel() {
            System.out.println(model + " is refueling");
        }
    }


