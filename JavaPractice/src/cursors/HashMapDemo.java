package cursors;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

import org.openqa.selenium.Keys;

public class HashMapDemo {

	public static void main(String[] args ) {
		// TODO Auto-generated method stub
		
		HashMap hm = new HashMap();
		hm.put(1,"abi");
		hm.put(2, "suresh");
		hm.put(3, "value");
		hm.put(4, "test");
		hm.put(5, "enter");
		System.out.println(hm);
		System.out.println("===================");
		for(int i=0;i<=hm.size()-1;i++) {
			System.out.println(hm.get(i));
			
		}
		System.out.println("========================");
		   Set key = hm.keySet();
		  Iterator keyi = key.iterator();
		  while(keyi.hasNext())
		  {
			  System.out.println(keyi.next());
		  }
		  System.out.println("======================");
		  
		        Collection value = hm.values();
		        Iterator valuei = value.iterator();
		        while(valuei.hasNext())
		        {
		        	System.out.println(valuei.next());
		        }
		        System.out.println("======================");
		       Set entries = hm.entrySet();
		     Iterator entriesi = entries.iterator();
		  while(entriesi.hasNext())
		  {
			 Entry me = (Map.Entry)entriesi.next();
			 System.out.println(me.getKey()+"========="+me.getValue());
		  }
			 
		  
		
	}

}

