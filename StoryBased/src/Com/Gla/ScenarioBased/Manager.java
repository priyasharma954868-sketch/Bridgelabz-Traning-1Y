package Com.Gla.ScenarioBased;

    class Manager extends Employee {
        private String department;

        public Manager(int empId, String name, String department) {
            super(empId, name);
            this.department = department;
        }

        @Override
        public String generateEmail() {
            return name.toLowerCase() + "." + department.toLowerCase() + "@company.com";
        }
    }
