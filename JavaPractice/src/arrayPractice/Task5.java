package arrayPractice;

public class Task5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 
		int num=2345;
		int count=0;
		int n=num;
		while(num!=0)
		{
			num=num/10;
			count++;
		}
		System.out.println("Total digit of number"           +n+    "is"        +count);
	}

}
