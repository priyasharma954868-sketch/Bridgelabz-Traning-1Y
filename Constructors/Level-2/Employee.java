
class Employee {

    public int employeeID;

    protected String department;

    private double salary;

    Employee(int employeeID, String department, double salary) {
        this.employeeID = employeeID;
        this.department = department;
        this.salary = salary;
    }

    public void setSalary(double salary) {
        if (salary > 0) {
            this.salary = salary;
        } else {
            System.out.println("Invalid salary amount!");
        }
    }

    public double getSalary() {
        return salary;
    }

    public void displayEmployeeDetails() {
        System.out.println("Employee ID: " + employeeID);
        System.out.println("Department: " + department);
        System.out.println("Salary: ₹" + salary);
        System.out.println("----------------------------");
    }
}

class Manager extends Employee {

    String teamName;
    Manager(int employeeID, String department, double salary, String teamName) {
        super(employeeID, department, salary);
        this.teamName = teamName;
    }

    void displayManagerDetails() {
        System.out.println("Employee ID: " + employeeID);   
        System.out.println("Department: " + department);    
        System.out.println("Team Name: " + teamName);
        System.out.println("Salary: ₹" + getSalary());      
        System.out.println("----------------------------");
    }
}

public class EmployeeRecords {
    public static void main(String[] args) {

        Employee emp1 = new Employee(101, "IT", 50000);
        emp1.displayEmployeeDetails();

        emp1.setSalary(55000);
        System.out.println("Updated Salary: ₹" + emp1.getSalary());

        Manager mgr1 = new Manager(201, "HR", 80000, "Recruitment Team");
        mgr1.displayManagerDetails();
    }
}