import java.util.Scanner;
class Triangle{
	public static void main(String args[]) {
		Scanner input = new Scanner(System.in);
		System.out.println("base");
		int b=input.nextInt();
		System.out.println("height");
		int h=input.nextInt();
		double A=b*h*0.5;
		double inch2=A*0.155;
		System.out.println("Area of triangle"+A);
		System.out.println("inch"+inch2);
	}
}

		
		