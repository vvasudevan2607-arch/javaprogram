package arrayPractice;

import java.util.ArrayList;
import java.util.Collections;

public class Task3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ArrayList al = new ArrayList();
			al.add(1);
			al.add(2);
			al.add(3);
			al.add(4);
			al.add(5);
			System.out.println("ArrayList"    +al);
			
			Collections.reverse(al);
			{
				System.out.println("Reverse Arraylist"    +al);
			}
	}

}
