package javapractice;

public class MethodPractice {
	
	public static void m1()
	{
		System.out.println("I am the static method 1");
		
	}
	
	public void m2()
	{
		System.out.println("I am the instance method 2");
	}
	
	public static void m3()
	{
		System.out.println("I am the static method 3");
	}
	
	public void m4()
	{
		System.out.println("I am the instance method 4");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		MethodPractice.m1();
		new MethodPractice().m2();
		MethodPractice.m3();
		new MethodPractice().m4();
	}
	static
	{
		System.out.println("I am the static block");
	}
	{
		System.out.println("I am the instance block");
	}
	public MethodPractice()
	{
		System.out.println("I am a constructor");
	}

}
