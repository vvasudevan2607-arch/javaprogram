package arrayPractice;

public class EvenOrOdd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 
		int a[]= {2,6,8,11,13,15,7};
		
		int even=0;
		int odd=0;
		
		for(int i=0;i<a.length;i++) {
			if(a[i]%2==0) {
				even++;
			}
			else
			{
				odd++;
			}
		}
		System.out.println("Even number is"    +even);
		System.out.println("Odd number is"    +odd);
	}

}
