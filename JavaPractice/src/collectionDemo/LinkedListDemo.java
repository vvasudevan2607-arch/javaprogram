package collectionDemo;

import java.util.LinkedList;

public class LinkedListDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	
		  LinkedList ll = new LinkedList<>();
		  
		  ll.add(78);
		  ll.add(true);
		  ll.add(4.5f);
		  ll.add(467237712d);
		  ll.add(3.5f);
		  ll.add(null);
		  ll.add(5.5f);
		  ll.add("manual");
		  ll.add('c');
		  ll.add(6727827188d);
		  ll.add(7.5f);
		  ll.add(3.5f);
		  ll.remove(null);
		  System.out.println("Linkedlist elements"  +ll);
		  System.out.println("size of the LinkedList"   +ll);
		  ll.remove("selenium");
		  System.out.println("size of the LinkedList"   +ll.size());
		  System.out.println("5th elements this list"   +ll.get(5));
	}

}
