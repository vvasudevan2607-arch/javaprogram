package com.java.basics;

public class DemoMethod{
	static int a=20;
	int b=10;
	
	public static void add()
	{
		int var1=10;
		int var2=10;
	System.out.println(var1+var2);
	System.out.println(DemoMethod.a+var1);
	}
	public static void sub()
	{
		int var1=8;
		int var2=7;
	System.out.println(var1-var2);
	System.out.println(new DemoMethod().b-var2);
	}
	public void mul()
	{
		int var1=5;
		int var2=3;
	System.out.println(var1*var2);
	System.out.println(new DemoMethod().b*var2);
	}
	public void div()
	{
		int var1=20;
		int var2=10;
	System.out.println(var1/var2);
	System.out.println(DemoMethod.a/var1);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		DemoMethod.add();
		DemoMethod.sub();
		new DemoMethod().mul();
		new DemoMethod().div();
	}

}
