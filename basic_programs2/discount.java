import java.util.Scanner;
class Discount{
	public static void main(String args[]) {
		Scanner input = new Scanner(System.in);
		System.out.println("fee");
		int f=input.nextInt();
		System.out.println("discount");
		int dis=input.nextInt();
		int A=(f*dis)/100;
		int P=f-dis;
		System.out.println("Amount"+A);
		System.out.println("Price"+P);
		
	}
}
