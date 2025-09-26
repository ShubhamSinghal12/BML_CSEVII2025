package Arrays;

public class MatrixProduct {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[][] arr = {{1,2,3},{10,20,30},{40,50,70},{10,3,2}};
		int[][] brr = {{1,10},{2,20},{3,30}};
		int[][] ans = matrixProduct(arr, brr);
		display(ans);
		

	}
	
	public static int[][] matrixProduct(int[][] arr, int[][] brr)
	{
		int[][] ans = new int[arr.length][brr[0].length];
		
		for(int i = 0; i < arr.length; i++)
		{
			for(int j = 0; j < brr[0].length;  j++)
			{
				int ps = 0 ;
				for(int k = 0; k <brr.length; k++)
				{
					ps += arr[i][k]*brr[k][j];
				}
				
				ans[i][j] = ps;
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
