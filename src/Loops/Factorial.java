package Loops;

public class Factorial {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
//		int num = 10;
//		int n = 1;
//		while(n <= num)
//		{
//			long fact = 1;
//			int i = 2;
//			while(i <= n)
//				fact *= i++;
//			
//			System.out.println(fact);
//			n += 1;
//		}
		
		int num = 10;
		int fact = 1;
		int n = 1;
		while(n <= num)
		{
			fact *= n;
			System.out.println(fact);
			 n += 1;
		}

	}

}
