import java.util.Scanner;
class Student{
	public static void main(String args[]) {
		Scanner input = new Scanner(System.in);
		System.out.println("pen");
		int a=input.nextInt();
		System.out.println("Student");
		int b=input.nextInt();
		int Q=a/b;
		int R=a-(b*Q);
		System.out.println("Quetient"+Q);
		System.out.println("Remainder"+R);
		
	}
}
