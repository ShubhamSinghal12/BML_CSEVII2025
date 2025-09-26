package Arrays;

import java.util.Arrays;

public class ArrayDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
//		int[] arr = {10,20,30,40,50};
//		int[] arr1 = {10,20,30,40,50};
//		int[] arr2 = arr;
//		System.out.println(arr);
//		System.out.println(arr[2]);
//		arr[2] = 300;
//		System.out.println(arr[2]);
//		display(arr);
		
		int n = 10;
//		int[] arr;
		int arr[];
//		arr = new int[n];
		arr = new int[] {1,2,3,4};
		
		System.out.println(Arrays.toString(arr));
		

	}
	public static void display(int[] arr)
	{
//		for(int i = 0; i < arr.length; i++)
//		{
//			System.out.println(arr[i]);
//		}
		
		for(int ele:arr)
		{
			System.out.println(ele);
		}
		
	}
	

}
