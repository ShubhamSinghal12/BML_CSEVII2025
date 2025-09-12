package Functions;

public class FDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a = 100;
		int b = 200;
		int c = add(a,b);
		System.out.println("In Main: "+c);
//		System.out.println(a);
	}
	
	public static int add(int a,int b)
	{
		int c = a+b;
		
		System.out.println(c);
		return c;
	}
	
	
	

}
