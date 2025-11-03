package javapractice;

public class ReturnType {
	
	public static int add(int a,int b,int c)
	{
		return a+b+c;
	}
	
	public int sub(int a, int b)
	{
		return a-b;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int addvalue=add(2,4,6);
		System.out.println("Add method return value "+addvalue);
		int subvalue=new ReturnType().sub(10,5);
		System.out.println("Sub method return value "+subvalue);
		System.out.println("Addition of two methods "+(addvalue+subvalue));
		System.out.println("Subtraction of two methods "+(addvalue-subvalue));
		System.out.println("Multiplication of two Methods "+(addvalue*subvalue));
		System.out.println("Division of two methods "+(addvalue/subvalue));
}
}


