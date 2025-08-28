package Lec2;

import java.util.Scanner;

public class Celsius_Farenheit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		Scanner sc = new Scanner(System.in);
		
		double c = sc.nextDouble();
		double f = c*(9/5.0)+32;
		
//		System.out.println(f);
		System.out.printf("%.1f",f);
	}

}
