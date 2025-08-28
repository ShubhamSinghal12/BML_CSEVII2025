package Loops;

public class DecimalToBinary {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
//		int n = 34125;
//		int sum = 0;
//		
//		while(n>0)
//		{
//			int rem = n%10;
//			sum += rem;
//			
//			n /= 10;
//		}
		
		int n = 18;
		int sum = 0;
		int pow = 1;
		
		while(n!= 0)
		{
			int rem = n%2;
			sum += rem*pow;
			
			pow *= 10;
			n /= 2;
		}
		
		
		System.out.println(sum);
		
		

	}

}
