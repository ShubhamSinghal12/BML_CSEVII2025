package Functions;


public class ArmstrongNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		System.out.println(noOfDigits(123));
//		System.out.println(isArmStrong(153));
		printAllArmstrong(1, 10000);
	}
	
	public static int noOfDigits(int n)
	{
		if(n == 0)
			return 1;
		
//		int nod = 0;
//		while(n != 0)
//		{
//			nod += 1;
//			n /= 10;
//		}
//		return nod;
		
		int nod = (int)Math.log10(n)+1;
		return nod;
	}
	
	
	public static boolean isArmStrong(int n)
	{
		int nod = noOfDigits(n);
		int sum = 0;
		int t = n;
		while(n!= 0)
		{
			int rem = n%10;
			sum += Math.pow(rem, nod);
			
			n /= 10;
		}
		return t == sum;
	}
	
	public static void printAllArmstrong(int l,int r)
	{
		for(int i = l; i <= r; i++)
		{
			if(isArmStrong(i))
			{
				System.out.println(i);
			}
		}
	}
	
	
	
	
	
	
	

}
