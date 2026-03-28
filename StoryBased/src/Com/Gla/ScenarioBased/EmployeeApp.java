package Com.Gla.ScenarioBased;

public class EmployeeApp {
    public static void main(String[] args) {

        Employee emp = new Employee(101, "Priya");
        Employee mgr = new Manager(102, "Rahul", "HR");

        System.out.println("Employee Email: " + emp.generateEmail());
        System.out.println("Manager Email: " + mgr.generateEmail());
    }
}
