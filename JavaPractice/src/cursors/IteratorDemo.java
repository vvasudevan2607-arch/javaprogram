package cursors;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;


public class IteratorDemo {



	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	        ArrayList al = new ArrayList();
	        al.add(78);
	        al.add("manual");
	        al.add('t');
	        al.add(true);
	        al.add(3.5f);
	        al.add(null);
	        al.add(6286772717d);
	        al.add(7637278961267d);
	        
	      
	        HashSet ll = new HashSet();
	        ll.add(78);
	        ll.add(null);
	        ll.add("admin");
	        ll.add(7.6f);
	        ll.add('r');
	        ll.add(false);
	        ll.add("java");
	        
	        
	        Iterator listi = al.iterator();
	        while(listi.hasNext())
	        {
	        	System.out.println(listi.next());
	        }
	        System.out.println("+++++++++++++++++++");
	        
	        Iterator seti = ll.iterator();
	        while(seti.hasNext())
	        {
	        	System.out.println(seti.next());
	        }
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        		
	        

	}
	

}
