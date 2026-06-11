package collection;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class Iterationprgm {

	public static void main(String[] args) {
		List<Integer> i = new LinkedList<Integer>();
		i.add(2);
		i.add(3);
		i.add(4);
		System.out.println(i);
		Iterator<Integer> s = i.iterator();
		while(s.hasNext()) {
			System.out.println(s.next());
			
		}
		s.remove();
		System.out.println(i);


	}

}
