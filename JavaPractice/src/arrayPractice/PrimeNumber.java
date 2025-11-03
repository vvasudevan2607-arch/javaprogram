package arrayPractice;

public class PrimeNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int start=2,last=100;
		
		
		for(int i=start;i<=last;i++) {
			  int  check=0;
			for(int j=1;j<=i;j++){
				if(i%j==0) {
					check++;
				}
				}
			if(check==2)
			{
				System.out.println(i);
			}
		}
	}

}
