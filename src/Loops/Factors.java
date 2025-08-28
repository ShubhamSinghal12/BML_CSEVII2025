package Loops;

public class Factors {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int n = 30;
		int i = 1;
		int count = 0;
		while(i <= n) {
			if(n%i == 0)
			{
				System.out.println(i);
				count += 1;
			}
			i += 1;
		}
		System.out.println(count);
		
		

	}

}
