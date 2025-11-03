package arrayPractice;

public class MaximumNumber2D {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a[][]= {{5,4,7,8,4},
		            {3,7,10,3,2},
		            {3,4,2,5}};
		int rowsize=a.length;
		System.out.println("Rowsize"    +rowsize);
		
		int max=a[0][0];
		for(int i=0;i<=a.length-1;i++) {
			
			int colomwnsize=a.length;
			System.out.println("Colomwn size"   +colomwnsize);
			for (int j=0;j<=a.length-1;j++) {
				if(max<a[i][j])
				{
					max=a[i][j];
				}
			}
		}
				System.out.println(max);
			
		
		   
		
	}

}
