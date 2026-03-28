package Com.Gla.ScenarioBased;

public class BankApp {
    public static void main(String[] args) {

        // Polymorphism (parent reference)
        Account acc1 = new SavingsAccount(101, 10000);
        Account acc2 = new CurrentAccount(102, 10000);

        System.out.println("Bank Name: " + Account.bankName);
        System.out.println("Savings Interest: ₹" + acc1.calculateInterest());
        System.out.println("Current Interest: ₹" + acc2.calculateInterest());
    }
}
