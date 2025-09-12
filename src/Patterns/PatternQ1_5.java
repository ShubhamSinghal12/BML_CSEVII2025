package Patterns;

public class PatternQ1_5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int n = 6;
		
//		int row = 1;
//		while(row <= n)
//		{
//			int cst = 1;
//			while(cst <= n)
//			{
//				System.out.print("* ");
//				cst += 1;
//			}
//			System.out.println();
//			row += 1;
//		}
		
		
		
//		int nst = 1;
//		int row = 1;
//		
//		while(row <= n)
//		{
//			int cst = 1;
//			while(cst <= nst)
//			{
//				System.out.print("* ");
//				cst += 1;
//			}
//			
//			System.out.println();
//			row += 1;
//			nst += 1;
//		}
		
		
//		int nst = n;
//		int row = 1;
//		
//		while(row <= n)
//		{
//			int cst = 1;
//			while(cst <= nst)
//			{
//				System.out.print("* ");
//				cst += 1;
//			}
//			
//			System.out.println();
//			row += 1;
//			nst -= 1;
//		}
		
		
//		int nsp = n-1;
//		int nst = 1;
//		int row = 1;
//		
//		while(row <= n)
//		{
//			int csp  = 1;
//			while(csp <= nsp)
//			{
//				System.out.print("  ");
//				csp += 1;
//			}
//			
//			int cst = 1;
//			while(cst <= nst)
//			{
//				System.out.print("* ");
//				cst += 1;
//			}
//			
//			nsp -= 1;
//			nst += 1;
//			row += 1;
//			System.out.println();
//		}
		
		
		
		int nsp = 0;
		int nst = n;
		int row = 1;
		
		while(row <= n)
		{
			int csp  = 1;
			while(csp <= nsp)
			{
				System.out.print("  ");
				csp += 1;
			}
			
			int cst = 1;
			while(cst <= nst)
			{
				System.out.print("* ");
				cst += 1;
			}
			
			nsp += 2;
			nst -= 1;
			row += 1;
			System.out.println();
		}
		

	}

}
