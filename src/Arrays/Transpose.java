package Arrays;

import java.util.Arrays;

public class Transpose {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[][] arr = {{1,2,3,4},{5,6,7,8},{9,10,11,12}};
		int[][] tarr = transpose(arr);
		display(arr);
		System.out.println();
		display(tarr);
		
		

	}
	
	public static int[][] transpose(int[][] arr)
	{
		int[][] ans = new int[arr[0].length][arr.length];
		
		for(int i = 0;i < arr.length; i++)
		{
			for(int j = 0; j < arr[i].length; j++)
			{
				ans[j][i] = arr[i][j];
			}
		}
		return ans;
	}
	
	public static void display(int[][] arr)
	{	
		for(int[] row:arr)
		{
			for(int ele: row)
			{
				System.out.print(ele+ " ");
			}
			System.out.println();
		}
	}
	
	

}
