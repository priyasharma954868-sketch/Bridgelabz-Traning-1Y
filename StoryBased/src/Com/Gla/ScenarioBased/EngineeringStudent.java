package Com.Gla.ScenarioBased;

    class EngineeringStudent extends Student {
        private String branch;

        // Constructor
        public EngineeringStudent(int rollNo, String name, double marks, String branch) {
            super(rollNo, name, marks);
            this.branch = branch;
        }

        // Method to display student with branch
        public void displayDetails() {
            // String concatenation (append branch to name)
            String fullName = name + " (" + branch + ")";

            System.out.println("Roll No: " + rollNo);
            System.out.println("Name: " + fullName);
            System.out.println("Marks: " + marks);
            System.out.println("Grade: " + calculateGrade());
        }
    }

