package com.java.basics;

public class SampleMethod {
	
	public static void m1()
	{
		System.out.println("i am static method1");
		new SampleMethod().m5();
	}
	public static void m2()
	{
		System.out.println("i am a static method2");
		new SampleMethod().m4();
	}
	public static void m3()
	{
		System.out.println("i am a static method3");
	}
	public void m4()
	{
		System.out.println("i am a instance method4");
		SampleMethod.m2();
	}
	public void m5()
	{
		System.out.println("i am a instance method5");
	}
	public void m6()
	{
		System.out.println("i am a instance method6");	
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		SampleMethod.m1();
		SampleMethod.m3();
		new SampleMethod().m6();
	}
	static
	{
		System.out.println("i am a static blocks");
	}
	{
		System.out.println("i am a instance block");
	}
	public SampleMethod()
	{
		System.out.println("i am a constractor");
	}
	
	
	
	
	
	
	
	
	
	
	
	
}
