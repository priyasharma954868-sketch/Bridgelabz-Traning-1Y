import java.util.*;	
import java.util.Arrays;
class LengthArray
{
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		int arr[]= new int[5];
		arr[0]=99;
		arr[1]=67;
		arr[2]=108;
		arr[3]=50;
		arr[4]=40;
		System.out.println("printing arr with to string");
		System.out.println(Arrays.toString(arr));
		System.out.println("using for loop");
		for(int i=0;i<arr.length;i++);
		{
			System.out.println("size of array:"+arr.length);
		}
	}
}

	