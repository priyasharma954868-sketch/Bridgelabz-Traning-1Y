import java.util.Scanner;
class Distance {
	public static void main(String args[]) {
		Scanner input = new Scanner(System.in);
		System.out.println("height");
		int h=input.nextInt();
		double inch=h*2.54;
		double feet=inch*12;
		System.out.println("inch"+inch);
		System.out.println("feet"+feet);
	}
}
