import java.util.Scanner;
class Calculator {
	public static void main(String args[]) {
		Scanner input = new Scanner(System.in);
		System.out.println("num1");
		double a=input.nextDouble();
		System.out.println("num2");
		double b=input.nextDouble();		
		double A=a+b;
		double S=a-b;
		double M=a*b;
		double D=a/b;
		System.out.println("Addition"+A);
		System.out.println("Subtraction"+S);
		System.out.println("Multiply"+M);
		Sysem.out.println("Division"+D);
	}
}


		
