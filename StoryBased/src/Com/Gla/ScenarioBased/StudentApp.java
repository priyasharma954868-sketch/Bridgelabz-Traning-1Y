package Com.Gla.ScenarioBased;

public class StudentApp {
    public static void main(String[] args) {

        Student s1 = new Student(101, "Priya", 75);
        EngineeringStudent s2 = new EngineeringStudent(102, "Rahul", 85, "CSE");

        System.out.println("---- General Student ----");
        System.out.println("Name: " + s1.name);
        System.out.println("Grade: " + s1.calculateGrade());

        System.out.println("\n---- Engineering Student ----");
        s2.displayDetails();
    }
}
