package Arrays;

import java.util.ArrayList;
import java.util.Collections;

public class ArrayListDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Integer> al = new ArrayList<Integer>();
		for(int i = 0; i < 5; i++)
		{
			al.add(i+1);
//			System.out.println(al);
		}
		System.out.println(al);
		System.out.println(al.size());
		al.add(al.size(), 10);
//		al.clear();
		System.out.println(al.contains(10));
//		al.equals(al);
		System.out.println(al.get(2));
		System.out.println(al.indexOf(10));
		System.out.println(al.isEmpty());
		System.out.println(al.remove(0));
		System.out.println(al.set(2,2000));
		al.sort(Collections.reverseOrder());
		Collections.reverse(al);
		System.out.println(al);
		
		for(Integer i: al)
		{
			System.out.println(i);
		}
		for(int i = 0; i < al.size(); i++)
		{
			System.out.println(al.get(i));
		}
		
		

	}

}
