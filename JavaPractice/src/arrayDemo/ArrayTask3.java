package arrayDemo;

public class ArrayTask3 {

	

	public static void main(String[] args ){
		// TODO Auto-generated method stub
		int a[]= {66,55,44,33,22,55};
		
		
	  int arraysize= a.length-1;
	  {
		  System.out.println("Arraysize"    +arraysize);
	  }
	  int temp=0;
	   
		for(int i=0;i<=a.length;i++)
		{
		
			for(int j=i+1;j<a.length;j++)
				if(a[i]>a[j])
				{
					temp=a[i];
					a[i]=a[j];
					a[j]=temp;}
			
				
		
				
		System.out.println(a[i]);
		}
		
	}

}





