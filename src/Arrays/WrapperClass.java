package Arrays;

public class WrapperClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int ai = 1000;
		
		// Packing
		
		Integer a = ai;
		Integer b = 128;
		
		Integer c = Integer.valueOf(1000);
		Integer d = new Integer(2000);
		
		System.out.println(a==b);
		
		
		// UnPacking
		int bi = b;
		System.out.println(bi);
		
		int ci = c.intValue();
		System.out.println(ci);

	}

}
