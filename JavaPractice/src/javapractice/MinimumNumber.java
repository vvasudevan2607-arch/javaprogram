package javapractice;

public class MinimumNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	int a[]= {79,24,22,18,76,43};
		
		int arraysize=a.length-1;
		{
			System.out.println("Array size   "+arraysize);
		}
		int max=a[0];
		for(int i=0;i<=arraysize;i++)
		{
			if(max<a[i])
			{
				max=a[i];
			}
		}
			{
				System.out.println(max);
			}
		



	}

}
