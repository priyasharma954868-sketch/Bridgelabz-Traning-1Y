package Com.Gla.ScenarioBased;

    class BusinessContact extends Contact {
        private String companyName;

        public BusinessContact(String name, String phoneNumber, String companyName) {
            super(name, phoneNumber);
            this.companyName = companyName;
        }

        @Override
        public void display() {

            System.out.println("Name: " + name.toUpperCase());

            System.out.println(String.format("Phone: %s", phoneNumber));
            System.out.println(String.format("Company: %s", companyName));
        }
    }



