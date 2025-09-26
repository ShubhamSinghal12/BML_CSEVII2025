package Arrays;

public class Arrays2D {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
//		int[][] arr = new int[4][3];
		int[][] arr = {{1,2,3},{4,5,6},{7,8,9},{10,11,12}};
		
		
//		int[] a1 = {1,2,3};
//		int[] a2 = {4,5};
//		int[] a3 = {6,7,8,9};
//		
//		int[][] arr = {a1,a2,a3};
		
		System.out.println(arr);
		System.out.println(arr[0]);
		System.out.println(arr[1]);
//		System.out.println(arr[2][3]);
		
		display(arr);
		
		waveDisplay(arr);

	}
	
	public static void waveDisplay(int[][] arr)
	{
		for(int i = 0; i < arr.length; i++)
		{
			if(i%2 ==0)
			{
				for(int j = 0; j < arr[i].length; j++)
				{
					System.out.print(arr[i][j]+" ");
				}
			}
			else {
				for(int j = arr[i].length-1; j >= 0; j--)
				{
					System.out.print(arr[i][j]+" ");
				}
			}
//			System.out.println();
		}
	}
	public static void display(int[][] arr)
	{
//		for(int i = 0; i < arr.length; i++)
//		{
//			for(int j = 0; j < arr[i].length; j++)
//			{
//				System.out.print(arr[i][j]+" ");
//			}
//			System.out.println();
//		}
		
		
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
