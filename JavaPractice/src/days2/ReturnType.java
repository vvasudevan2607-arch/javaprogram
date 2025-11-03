package days2;

public class ReturnType {
	
	public static int add(int a,int b,int c)
	{
		return a+b;
	}
	public int sub(int a,int b)
	{
		return a-b;
	}
	public static int mul(int a,int b)
	{
		return a*b;
	}
	public int div(int a,int b)
	{
		return a/b;
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int addvalue =add(2,3,4);
		System.out.println("Add the total value"+    +addvalue);
		int subvalue=new ReturnType().sub(10, 5);
		System.out.println("Sub the total value"          +subvalue);
		int mulvalue=mul(10,2);
		System.out.println("Multiple the two value"     +mulvalue);
		int divvalue=new ReturnType().div(30,6);
		System.out.println("Division the value"      +divvalue);
		
		
	}

}
