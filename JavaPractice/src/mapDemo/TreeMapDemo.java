package mapDemo;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.TreeMap;

public class TreeMapDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		TreeMap tm = new TreeMap();
		tm.put(1, "Raja");
		tm.put(2, null);
		tm.put(3, 7654);
		tm.put(4, 3421);
		tm.put(5, 8765);
		tm.put(6, 7689);
		tm.put(7, 6547);
		tm.put(8, 6547);
		tm.put(9, 9805);
		tm.put(10, 6542);
		System.out.println(tm);
		System.out.println("========================");
		
		for(int i=1;i<=tm.size()-1;i++)
		{
			System.out.println(tm.get(i));
		}
		System.out.println("==========================");
		
		Set keys = tm.keySet();
		   Iterator keysi = keys.iterator();
		   while(keysi.hasNext())
		   {
			   System.out.println(keysi.next());
		   }
	System.out.println("=========================");
	
		Collection values = tm.values();
		Iterator valuesi = values.iterator();
		while(valuesi.hasNext())
		{
			System.out.println(valuesi.next());
		}
		System.out.println("==========================");
		
		Set entry = tm.entrySet();
		Iterator entryi = entry.iterator();
		while(entryi.hasNext())
		{
			 
			Entry me = (Map.Entry)(entryi.next());
			{
			System.out.println(me.getKey()+"==============="+me.getValue());
		}
		}
		 
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
