import java.util.Scanner;
class Max{
	public static void main(String args[]){
		Scanner input = new Scanner(System.in);
		System.out.println("no.of student");
		int n=input.nextInt();
		double Max=(n*(n-1))/2;
		System.out.println("max no. of handshake"+Max);
	}
}

	
	
