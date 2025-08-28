package Loops;

public class fibonacci {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		long a = 0;
		long b = 1;
		int num = 50;
		for(int i = 1; i <= num; i++)
		{
			System.out.println(a);
			
			long c = a+b;
			a = b;
			b = c;
			
		}

	}

}
