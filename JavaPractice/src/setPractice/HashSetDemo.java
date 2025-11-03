package setPractice;

import java.util.HashSet;

public class HashSetDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		HashSet<Object> ll = new HashSet<Object>();
		ll.add(78);
		ll.add(null);
		ll.add("admin");
		ll.add(5.5f);
		ll.add('r');
		ll.add(false);
		ll.add("java");
		ll.add(4.5f);
		ll.add("selenium");
		ll.add(88);
		System.out.println("Hashset elements"    +ll);
		System.out.println("size of the hashset"    +ll.size());
		ll.remove(false);
		System.out.println("Hash elements"     +ll);
		System.out.println("size elements of this"    +ll.size());
		
	}

}
