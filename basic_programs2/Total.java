import java.util.Scanner;
class Total{
	public static void main(String args[]){
		Scanner input = new Scanner(System.in);
		System.out.println("unit price");
		int a=input.nextInt();
		System.out.println("quantity");
		int b=input.nextInt();
		double TP=a*b;
		System.out.println("total price"+TP);
	}
}

	