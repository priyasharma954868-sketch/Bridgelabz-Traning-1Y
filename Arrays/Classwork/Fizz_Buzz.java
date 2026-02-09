import.java.util.*;
class Fizz_Buzz
{
	public static void main(String...args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.print("enter a number");
		int num=20;
		if(num<0)
		{
			System.out.println("Invalid")
			return;
		}
		String result[]=new int[20]
		for(i=0;i<num;i++)
			if (num%3==0&&num%5==0)
			{
				result[i]="FizzBuzz";
			}
			else if(num%3==0)
			{
				result[i]="Fizz";
			}
			else if(num%5==0)
			{
				result[i]="Buzz";
			}
			else
			{
				result[i]=String.valueOf(i);
			}
	}
}

	
		