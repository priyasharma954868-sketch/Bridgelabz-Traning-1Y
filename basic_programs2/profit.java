import java.util.Scanner;
class profit{
	public static void main(String args[]) {
		Scanner input = new Scanner(System.in);
		System.out.println("cost price");
		int cp=input.nextInt();
		System.out.println("selling price");
		int sp=input.nextInt();
		int P=sp-cp;
		System.out.println("Profit"+P);
	}
}

		