package Com.Gla.ScenarioBased;

    class SavingsAccount extends Account {

        public SavingsAccount(int accountNumber, double balance) {
            super(accountNumber, balance);
        }

        @Override
        public double calculateInterest() {
            return balance * 0.04; // 4% interest
        }
    }
