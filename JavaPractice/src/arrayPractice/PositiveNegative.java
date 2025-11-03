package arrayPractice;

public class PositiveNegative {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a[]= {-3,-4,-7,4,-6,4,3,-5};
		int pos=0;
		int neg=0;
		
		for(int num:a)
		{
			if (num>=0)
				pos++;
			else 
				neg++;
		}
		System.out.println("positive number:"     +pos );
		System.out.println("negative number:"      +neg);
	}

}
