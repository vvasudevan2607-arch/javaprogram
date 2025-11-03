package arrayPractice;

public class Task2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		int a[]= {20,30,14,50,60,80};
		
		 int max=a[0];
		int min =a[0];
		
		for(int i=0;i<a.length;i++) {
			if(max<a[i]) {
				max=a[i];
			}
			else if(min>a[i]) {
				min=a[i];}
		}
		System.out.println("largest number:"     +max);
		System.out.println("Smallest number:"     +min);
				
				
			
		}
	}
