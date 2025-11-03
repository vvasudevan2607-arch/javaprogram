package javapractice;

public class NestedIf {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a=5;
		int b=1;
		
		if(a==5) //condition true so jump to b
		{
			if(b==10)
			{
				System.out.println("a=5 and b=10");//condition false so op is b
			}
			else
			{
				System.out.println("b is not equal to 10");
			}
		}
			else
			{
				System.out.println("a is not equal to 5");
			}


	}

}
