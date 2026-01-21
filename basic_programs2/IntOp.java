import java.util.Scanner;
class IntOp{
	public static void main(String args[]) {
		Scanner input = new Scanner(System.in);
		System.out.println("int1");
		int a=input.nextInt();
		System.out.println("int2");
		int b=input.nextInt();
		System.out.println("int3");
		int c=input.nextInt();
		int O1=a+b*c;
		int O2=a*b+c;
		int O3=c+a/b;
		int O4=a%b+c;
		System.out.println("int operation 1"+O1);
		System.out.println("int operation 2"+O2);
		System.out.println("int operation 3"+O3);
		System.out.println("int operation 4"+O4);
	}
}

		
		
		
		
		
	
	