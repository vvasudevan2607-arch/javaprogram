package com.java.basics;

public class MethodPractice 
{
	int var1=10;
	int var2=10;
	public static void cal1()
	{
		int a=10;
		int b=5;
		System.out.println(a+b);
		System.out.println(a-b);
		System.out.println(a*b);
		System.out.println(a/b);
	}
	public static void cal2()
	{
		int a=20;
		int b=10;
		System.out.println(a/b);
		System.out.println(a-b);
		System.out.println(a*b);
	}
	public void cal3()
	{
		System.out.println(var1=var2);
		System.out.println(var1-var2);
		System.out.println(var1*var2);
		System.out.println(var1/var2);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		MethodPractice.cal1();
		MethodPractice.cal2();
		new MethodPractice().cal3();
	}

}
