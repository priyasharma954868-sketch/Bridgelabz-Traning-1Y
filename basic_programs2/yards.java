import java.util.Scanner;
class Yards{
	public static void main(String args[]){
		Scanner input = new Scanner(System.in);
		System.out.println("distance in feet");
		int df=input.nextInt();
		double Y=df*3;
		double M=Y*1760;
		System.out.println("yards"+Y);
		System.out.println("Miles"+M);
	}
}
