package exceptionHandling;

public class CompileTimeException {

	public static void main(String[] args) 
		throws InterruptedException{
		// TODO Auto-generated method stub
		
		for(int i=1;i<=5;i++)
		{
			Thread.sleep(2000);
			System.out.println(i);
		}
	}

}
