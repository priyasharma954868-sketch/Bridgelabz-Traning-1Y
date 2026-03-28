package Com.Gla.ScenarioBased;

    class ElectronicProduct extends Product {
        private String brand;

        public ElectronicProduct(int productId, String productName, String brand) {
            super(productId, productName);
            this.brand = brand;
        }

        @Override
        public boolean isMatch(String keyword) {
            String key = keyword.toLowerCase();

            return productName.toLowerCase().contains(key) ||
                    brand.toLowerCase().contains(key) ||
                    brand.equalsIgnoreCase(keyword); // exact match ignoring case
        }
    }




