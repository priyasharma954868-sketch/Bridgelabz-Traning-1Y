
class Student {

    public int rollNumber;

    protected String name;

    private double CGPA;

    Student(int rollNumber, String name, double CGPA) {
        this.rollNumber = rollNumber;
        this.name = name;
        this.CGPA = CGPA;
    }

    public double getCGPA() {
        return CGPA;
    }

    public void setCGPA(double CGPA) {
        if (CGPA >= 0.0 && CGPA <= 10.0) {
            this.CGPA = CGPA;
        } else {
            System.out.println("Invalid CGPA! Must be between 0 and 10.");
        }
    }
    public void displayStudentDetails() {
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Name: " + name);
        System.out.println("CGPA: " + CGPA);
        System.out.println("----------------------------");
    }
}

class PostgraduateStudent extends Student {

    String specialization;
    PostgraduateStudent(int rollNumber, String name, double CGPA, String specialization) {
        super(rollNumber, name, CGPA);
        this.specialization = specialization;
    }

    void displayPostgraduateDetails() {
        System.out.println("Roll Number: " + rollNumber); 
        System.out.println("Name: " + name);           
        System.out.println("Specialization: " + specialization);
        System.out.println("CGPA: " + getCGPA());          
        System.out.println("----------------------------");
    }
}

public class UniversityManagement {
    public static void main(String[] args) {

        Student s1 = new Student(101, "Priya Sharma", 8.5);
        s1.displayStudentDetails();

        // Modifying CGPA using setter
        s1.setCGPA(9.1);
        System.out.println("Updated CGPA: " + s1.getCGPA());

        PostgraduateStudent pg1 =
                new PostgraduateStudent(201, "Rahul Verma", 8.8, "Data Science");
        pg1.displayPostgraduateDetails();
    }
}