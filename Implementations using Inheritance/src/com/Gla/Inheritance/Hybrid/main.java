package com.Gla.Inheritance.Hybrid;

import com.Gla.Inheritance.AssistedProblem.Developer;
import com.Gla.Inheritance.AssistedProblem.Employee;
import com.Gla.Inheritance.AssistedProblem.Intern;
import com.Gla.Inheritance.AssistedProblem.Manager;
import com.Gla.Inheritance.ElectricVehicle;
import com.Gla.Inheritance.PetrolVehicle;

public class main {
    public static void main(String[] args) {
        Worker w1 = new Chef("Arjun", 1, "Italian");
        Worker w2 = new Waiter("Rohit", 2, 5);

        w1.performDuties();
        w2.performDuties();
    }
}
public class Main {
    public static void main(String[] args) {
        ElectricVehicle ev = new ElectricVehicle(150, "Tesla");
        PetrolVehicle pv = new PetrolVehicle(180, "Honda");

        ev.displayInfo();
        ev.charge();

        pv.displayInfo();
        pv.refuel();
    }

    public class Main {
        public static void main(String[] args) {
            Employee e1 = new Manager("Rahul", 101, 80000, 5);
            Employee e2 = new Developer("Ankit", 102, 60000, "Java");
            Employee e3 = new Intern("Priya", 103, 20000, 6);

            e1.displayDetails();
            System.out.println();

            e2.displayDetails();
            System.out.println();

            e3.displayDetails();
        }
    }
}

