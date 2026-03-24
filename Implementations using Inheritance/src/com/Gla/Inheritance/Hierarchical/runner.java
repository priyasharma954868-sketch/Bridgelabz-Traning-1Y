package com.Gla.Inheritance.Hierarchical;

public class runner {
    public static void main(String[] args) {
        BankAccount a1 = new SavingsAccount(101, 50000, 4.5);
        BankAccount a2 = new CheckingAccount(102, 30000, 10000);
        BankAccount a3 = new FixedDepositAccount(103, 100000, 12);

        a1.displayAccountType();
        a2.displayAccountType();
        a3.displayAccountType();
    }
        public class runner {
        public static void main(String[] args) {
            Person p1 = new Teacher("Amit", 35, "Math");
            Person p2 = new Student("Riya", 20, "A");
            Person p3 = new Staff("Raj", 40, "Administration");

            p1.displayRole();
            p2.displayRole();
            p3.displayRole();
        }
    }
}




   