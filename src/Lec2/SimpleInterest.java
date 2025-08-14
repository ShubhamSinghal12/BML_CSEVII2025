package Lec2;

import java.util.Scanner;

public class SimpleInterest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int p = sc.nextInt();
		float r = sc.nextFloat();
		int y = sc.nextInt();
		
		System.out.println(p*r*y/100);
	}

}
