package Arrays;

import java.util.Arrays;
import java.util.Scanner;

public class Arrays2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] arr = new int[n];
		
		for(int i = 0; i < arr.length; i++)
		{
			arr[i] = sc.nextInt();
		}
		System.out.println(Arrays.toString(arr));
		System.out.println(maximum(arr));
		System.out.println(minimum(arr));

	}
	
	public static int maximum(int[] arr)
	{
		int m = Integer.MIN_VALUE;
		System.out.println(m);
		for(int i = 0; i < arr.length; i++)
		{
			if(arr[i] > m)
			{
				m = arr[i];
			}
		}
		return m;
	}
	public static int maximumIndex(int[] arr)
	{
		int m = 0;
		System.out.println(m);
		for(int i = 0; i < arr.length; i++)
		{
			if(arr[i] > arr[m])
			{
				m = i;
			}
		}
		return m;
	}
	
	public static int minimum(int[] arr)
	{
		int m = Integer.MAX_VALUE;
		System.out.println(m);
		for(int i = 0; i < arr.length; i++)
		{
			if(arr[i] < m)
			{
				m = arr[i];
			}
		}
		return m;
	}
	
	
	
	

}
