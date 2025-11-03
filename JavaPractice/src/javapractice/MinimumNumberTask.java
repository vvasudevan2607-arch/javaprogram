package javapractice;

public class MinimumNumberTask {

			public static void main(String[] args) {
				// TODO Auto-generated method stub
				int a[]= {50,30,50,20,10,30};
				
				int arraysize=a.length-1;
				{
					System.out.println("Array size   "+arraysize);
				}
				int min=a[0];
				for(int i=0;i<=arraysize;i++)
				{
					if(min>a[i])
					{
						min=a[i];
					}
				}
				{
					System.out.println(min);
				}
			}
}
						
					
				
				
			


		


	


