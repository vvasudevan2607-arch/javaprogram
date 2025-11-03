package javapractice;

public class VariablePractice {
	static int a=15;
	int b;	
	
	public static void add()
	{
		int var1=7; 
		int var2=12;
		System.out.println(VariablePractice.a+var2);
	}
	
	public static void sub()
	{
		int var3=5;
		int var4=0;
		System.out.println(var3-var4);
	}
	
	public void mul()
	{
		int var6=5;
		System.out.println(VariablePractice.a*var6);
	}
	
	public void div()
	{
		int var5=15;
		System.out.println(VariablePractice.a/var5);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		VariablePractice.add();
		new VariablePractice().mul();
		new VariablePractice().div();
		VariablePractice.sub();


	}

}
