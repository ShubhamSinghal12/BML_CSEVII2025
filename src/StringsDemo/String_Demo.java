package StringsDemo;

import java.util.Arrays;
import java.util.Scanner;

public class String_Demo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		String s1 = "Hello";
//		String s2 = "Hello";
//		String s3 = new String("Hello");
//		System.out.println(s1 == s2);
//		System.out.println(s1 == s3);
//		
//		System.out.println(s1);
//		System.out.println(s2);
//		System.out.println(s3);
//		
//		
//		System.out.println(s1.equals(s2));
//		System.out.println(s1.equals(s3));
//		
		
//		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter a String: ");
//		String s = sc.next();
//		String s = sc.nextLine();
//		char ch = sc.next().charAt(0);
		
//		System.out.println(s);
//		System.out.println(s.length());
//		System.out.println(s.charAt(0));
//		System.out.println(s.concat(" Bye Bye"));
//		System.out.println(s + " Bye Bye");
//		System.out.println(10 + s);
//		System.out.println(10 + "Helo");
//		System.out.println(10 + "Hello"+20);
//		System.out.println(10 + 20 + "Hello");
//		System.out.println("Hello" + 10.3 + 20);
		
//		System.out.println(s.endsWith("llo"));
//		System.out.println(s.startsWith("Hel"));
		
//		System.out.println(s.indexOf('x'));
//		System.out.println(s.indexOf("ll"));
//		System.out.println(s.lastIndexOf('l'));
//		
//		System.out.println(s.toLowerCase());
//		String s1 = s.replace("ll", "X");
//		System.out.println(s.replace('l', 'X'));
//		System.out.println(s1);
//		System.out.println(s);
//		
//		System.out.println(s.substring(1,5));
//		
//		System.out.println(Arrays.toString(s.split("l")));
		
		System.out.println(reverseWords("The sky is Blue"));

	}
	
	
	public static String reverseWords(String st)
	{
		String[] words = st.split(" ");
		int i = 0;
		int j = words.length-1;
		while(i < j)
		{
			String t = words[i];
			words[i] = words[j];
			words[j] = t;
			
			i++;
			j--;
		}
		
		String s = "";
		for(i = 0; i < words.length-1; i++)
		{
			s += words[i] +" ";
		}
		
		return s+words[i];
	}

}
