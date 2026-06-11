package collection;

import java.util.LinkedList;
import java.util.List;

public class Newprgm {

	public static void main(String[] args) {
		List<Integer> i = new LinkedList<Integer>();
		i.add(2);
		i.add(4);
		i.add(4);
		i.add(5);
		i.add(2);
		System.out.println(i);
		System.out.println(i.get(0));
		i.set(0, 8);
		System.out.println(i);
		System.out.println(i.size());
		System.out.println(i.isEmpty());
		System.out.println(i.contains(4));
		i.remove(4);
		System.out.println(i);
		System.out.println(i.indexOf(7));
		i.add(5);
		System.out.println(i);
		System.out.println(i.indexOf(5));
		System.out.println(i.lastIndexOf(5));
		

		
	}

}
