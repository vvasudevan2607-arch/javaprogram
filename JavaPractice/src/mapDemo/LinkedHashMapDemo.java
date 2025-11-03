package mapDemo;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class LinkedHashMapDemo {



	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	         LinkedHashMap lh = new LinkedHashMap();
	         lh.put(1, 'a');
	         lh.put(2, null);
	         lh.put(3, 'c');
	         lh.put(4, 'd');
	         lh.put(5, 'e');
	         lh.put(6, 'f');
	         lh.put(7, 'g');
	         lh.put(8, 'h');
	         lh.put(9, 'i');
	         lh.put(10, 'j');
	         System.out.println(lh);
	         System.out.println("===================");
	         
	         for(int i=1;i<=lh.size()-1;i++)
	         {
	        	 System.out.println(lh.get(i));
	         }
	         System.out.println("=========================");
	         
	        Set keys = lh.keySet();
	        Iterator keysi = keys.iterator();
	        while(keysi.hasNext())
	        {
	        	System.out.println(keysi.next());
	        }
	        System.out.println("==========================");
	        
	      Collection values = lh.values();
	      Iterator valuesi = values.iterator();
	      while(valuesi.hasNext())
	      {
	    	  System.out.println(valuesi.next());
	      }
	      System.out.println("=========================");
	      
	      Set entries = lh.entrySet();
	      Iterator entrisi = entries.iterator();
	      while(entrisi.hasNext())
	      {
	       
			Map.Entry me = (Map.Entry)entrisi.next();
	      
	         System.out.println(me.getKey()+"============="+me.getValue());
	        		 
	        		 
	}

}
}
