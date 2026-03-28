package Com.Gla.ScenarioBased;

    class CurrentAccount extends Account {

        public CurrentAccount(int accountNumber, double balance) {
            super(accountNumber, balance);
        }

        @Override
        public double calculateInterest() {
            return balance * 0.02; // 2% interest
        }
    }

