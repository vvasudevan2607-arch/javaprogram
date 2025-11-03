package setPractice;

import java.util.LinkedHashSet;

public class LinkedHashSetdemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		LinkedHashSet ll = new LinkedHashSet();
		
		ll.add(78);
		ll.add(null);
		ll.add("admin");
		ll.add(5.5f);
		ll.add('r');
		ll.add(false);
		ll.add("java");
		ll.add(4.4f);
		ll.add("selenium");
		ll.add(88);
		ll.add(88);
		ll.add(null);
		System.out.println("LinkedHashSet elements"     +ll);
		System.out.println("Size elements of this"    +ll.size());
		ll.remove(78);
		System.out.println("LinkedHashSet elements"     +ll);
		System.out.println("Size elements of this"     +ll.size());
		
		
		
		
	}

}
