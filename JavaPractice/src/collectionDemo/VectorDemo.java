package collectionDemo;

import java.util.Vector;

public class VectorDemo {

	public static void main(String[] args) {
		
		Vector<Object> ll = new Vector<Object>();
		
		ll.add(78);
		ll.add(true);
		ll.add("admin");
		ll.add(7.6f);
		ll.add('r');
		ll.add(null);
		ll.add(78);
		ll.add("java");
		ll.add(7.7f);
		ll.add('r');
		ll.add(false);
		ll.add(88);
		ll.add(null);
		System.out.println("Vector elements"   +ll);
		System.out.println("size of the vector"   +ll.size());
		ll.remove(7.7f);
		System.out.println("Size of the Vector"   +ll.size());
		System.out.println("10th elements of this"    +ll.get(10));
		
		
		
		
		
	}
	
	
	
	}
