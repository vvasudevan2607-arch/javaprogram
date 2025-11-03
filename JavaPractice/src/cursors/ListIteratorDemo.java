package cursors;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;
import java.util.Vector;

public class ListIteratorDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		LinkedList ll = new LinkedList();
		ll.add(7.8f);
		ll.add(true);
		ll.add(null);
		ll.add("manual");
		ll.add(null);
		ll.add(5.5f);
		ll.add(7.6f);
		ll.add(12.3f);
		ll.add(98.5f);
		
		  Vector vv = new Vector();
		vv.add(7.7f);
		vv.add('r');
		vv.add(false);
		vv.add("selenium");
		vv.add(88);
		vv.add(null);
		
		ListIterator li = ll.listIterator();
		while(li.hasNext())
		{
			System.out.println(li.next());
		}
		System.out.println("==================");
		 
			Iterator vi = vv.iterator();
			while(vi.hasNext())
			{
				System.out.println(vi.next());
			}
		
		
		
		
		
		
		
	}

}
