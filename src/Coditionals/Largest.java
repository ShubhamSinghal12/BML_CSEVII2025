package Coditionals;

import java.util.Scanner;

public class Largest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc  =new Scanner(System.in);
		int a = sc.nextInt();
		int b = sc.nextInt();
		int c = sc.nextInt();
		int d = sc.nextInt();
		
		if(a >= b && a >= c && a >= d)
		{
			System.out.println(a + " is the largest");
			if(b >= c && b >= d)
			{
				System.out.println(b+" is the second largest");
				if(c < d)
				{
					System.out.println(c+" is smallest");
				}
				else
				{
					System.out.println(d+" is smallest");
				}
			}
			else if(c >= d)
			{
				System.out.println(c+" is the second largest");
				if(b < d)
				{
					System.out.println(b+" is smallest");
				}
				else
				{
					System.out.println(d+" is smallest");
				}
			}
			else {
				System.out.println(d+" is the second largest");
				if(c < b)
				{
					System.out.println(c+" is smallest");
				}
				else
				{
					System.out.println(b+" is smallest");
				}
			}
		}
		else if(b >= c && b >= d)
		{
			System.out.println(b+" is the largest");
		}
		else if(c >= d)
		{
			System.out.println(c+" is the largest");
		}
		else
		{
			System.out.println(d+ " is the largest");
		}
		
		

	}

}
