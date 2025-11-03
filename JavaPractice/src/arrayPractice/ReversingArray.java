package arrayPractice;

public class ReversingArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[]= {10,20,30,40,50};
		
		for(int i=0;i<a.length;i++)
		{
			System.out.println(a[i]);
		}
		System.out.println("After releasing array");
		
		for(int j=a.length-1;j>=0;j--)
		{
			System.out.println(a[j]);
		}
	}

}
