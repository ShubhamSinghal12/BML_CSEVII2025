package ClassesDemo;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Person p1 = new Person("Shubham");
		Person p2= new Person();
		Person p3 = p1;
		
//		System.out.println(p1.name+" "+p1.age);
		p1.introduceYourself("Ram");
		
//		System.out.println(p1);
//		System.out.println(p2);
//		
//		p1.name = "Shubham";
//		p1.age = 28;
//		
//		System.out.println(p1.name);
//		System.out.println(p1.age);
//		
//		p2.name = "Utkarsh";
//		p2.age = 20;
//		System.out.println(p2.name + " "+ p2.age);
//		
//		p1.introduceYourself("Megha");
//		p2.introduceYourself("Elon");
//		p3.introduceYourself("Ram");
		
		
//		add(100);
//		add(10.8f,20.3f);

	}
	
	
	public static void add(int a)
	{
		System.out.println(a+10);
	}
	public static void add(int a, int b)
	{
		System.out.println(a+b);
	}
	public static void add(float a,float b)
	{
		System.out.println(a+b);
	}
	
	
	
	
	

}
