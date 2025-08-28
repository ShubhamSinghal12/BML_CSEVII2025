package Loops;

public class PrimeNo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int num = 100;
		int n = 2;
		while(n <= num)
		{
			int i = 2;
			int count = 0;
			while(i*i < n) {
				if(n%i == 0)
				{
					count += 1;
					break;
				}
				i += 1;
			}
			if(count == 0)
			{
				System.out.println(n +" - Prime");
			}
//			else {
//				System.out.println(n +" - Not Prime");
//			}
			n += 1;
		}
		
//		System.out.println(i);

	}

}
