import java.util.Scanner;
class Q_R{
	public static void main("String args[]){
		Scanner input = new Scanner(System.in);
		System.out.println("n1");
		int a=input.nextInt();
		System.out.println("n2");
		int b=input.nextInt();
		int Q=a/b;
		int R=a%b;
		System.out.println("Quetient"+Q);
		System.out.println("Remainder"+R);
	}
}
