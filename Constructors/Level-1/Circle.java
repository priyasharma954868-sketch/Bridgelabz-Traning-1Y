import java.util.Scanner;

class Circle {

    double radius;

    Circle() {
        this(1.0);   
        System.out.println("Default Constructor Called");
    }

    Circle(double radius) {
        this.radius = radius;
        System.out.println("Parameterized Constructor Called");
    }
	
    double calculateArea() {
        return Math.PI * radius * radius;
    }

    void display() {
        System.out.println("Radius: " + radius);
        System.out.println("Area  : " + calculateArea());
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Circle using Default Constructor:");
        Circle c1 = new Circle();
        c1.display();
		
        System.out.print("\nEnter radius: ");
        double r = sc.nextDouble();

        System.out.println("\nCircle using Parameterized Constructor:");
        Circle c2 = new Circle(r);
        c2.display();

        sc.close();
    }
}