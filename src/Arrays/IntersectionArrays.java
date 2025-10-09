package Arrays;

import java.util.ArrayList;

public class IntersectionArrays {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] arr1 = {1,1,1,2,2,3,3,3,4,4,4,4,5,5,6,6,6,7,7,8,8,8,10};
		int[] arr2 = {1,1,2,4,4,6,6,7,7,7,7,8,9,9,9,10,10,10};
		
		int i = 0,j = 0;
		ArrayList<Integer> ans = new ArrayList<Integer>();
		while(i < arr1.length && j < arr2.length)
		{
			if(arr1[i] == arr2[j])
			{
				ans.add(arr1[i]);
				i += 1;
				j += 1;
			}
			else if(arr1[i] > arr2[j])
			{
				j += 1;
			}
			else
			{
				i += 1;
			}
		}
		System.out.println(ans);

	}

}
