import java.util.Scanner;
class Vol{
	public static void main(String args[]) {
		Scanner input = new Scanner(System.in);
		System.out.println("pi");
		double pi=input.nextDouble();
		System.out.println("r in km");
		int rkm=input.nextInt();
		double Vkm3=pi*rkm*rkm*rkm*1.3;
		double M3=Vkm3*0.2399;
		System.out.println("Volume of earth"+Vkm3);
		System.out.println("Miles"+M3);
	}
}
