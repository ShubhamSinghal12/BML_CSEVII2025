import java.util.Scanner;

public class Switch_Case {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Main Menu -- Area Calculation");
		System.out.println("1. Rectangle");
		System.out.println("2. Triangle");
		System.out.println("3. Circle");
		System.out.println("Enter your choice: ");
		int n = sc.nextInt();
		
		switch(n) {
			
		case 1: System.out.println("Area of Rectangle");
				System.out.println("Enter length: ");
				int l = sc.nextInt();
				System.out.println("Enter Breadth: ");
				int b = sc.nextInt();
				System.out.println("Area: "+l*b);
				break;
		case 2: System.out.println("Area of Triangle");
				System.out.println("Enter height: ");
				int h = sc.nextInt();
				System.out.println("Enter Base: ");
				int base = sc.nextInt();
				System.out.println("Area: "+0.5*h*base);
				break;
		case 3: System.out.println("Area of Circle");
				System.out.println("Enter radius: ");
				int r = sc.nextInt();
				System.out.println("Area: "+Math.PI*r*r);
				break;
		default: System.out.println("Invalid Choice");
		}
		
		System.out.println("Thanks");
		

	}

}
