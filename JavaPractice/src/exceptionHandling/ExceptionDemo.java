package exceptionHandling;

public class ExceptionDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[]= {1,2,3,4};
		int b=0;
		try
		{
			System.out.println(a[6]/b);
		}
		catch(ArithmeticException e)
		{
			System.out.println("this value is not divided");
		}
		catch(ArrayIndexOutOfBoundsException e)
		{
			System.out.println("array index out of value does not divided");
		}
		finally
		{
			System.out.println("Try catches finished");
		}
		
		
		
		
		
		
		
			
		
	}

}
