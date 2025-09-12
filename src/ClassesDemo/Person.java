package ClassesDemo;

public class Person {
	
	private String name = "xyz";
	int age = 10;
	
	public Person()
	{
		this("abc");
	}
	public Person(String name)
	{
		this(name,0);
//		this.name = name;
//		this.age = 0;
	}
	public Person(String name,int age)
	{
		this.name = name;
		this.age = age;
	}
	
	
	public void introduceYourself(String name) {
		System.out.println("Hi "+name+". I am "+this.name);
		System.out.println(this);
		
	}
	

}
