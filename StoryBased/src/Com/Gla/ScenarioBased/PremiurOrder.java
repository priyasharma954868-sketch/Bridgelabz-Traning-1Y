package Com.Gla.ScenarioBased;

    class PremiumOrder extends Order {

        public PremiumOrder(int orderId, double baseAmount) {
            super(orderId, baseAmount);
        }

        @Override
        public double calculateBill() {
            // 20% discount
            double discount = 0.2 * baseAmount;
            return (baseAmount - discount) + deliveryCharge;
        }
    }

