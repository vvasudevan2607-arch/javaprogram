package com.java.basics;

public class MethodVariable {
	public static void add()
	{
		System.out.println("I am a add");
		new MethodVariable().mul();
	}
	public static void sub()
	{
		System.out.println("I am a sub");
		MethodVariable.add();
	}
	public void mul()
	{
		System.out.println("I am a mul");
		
	}
	public void div()
	{
		System.out.println("I am a div");
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		MethodVariable.sub();
		new MethodVariable().div();
	}
	

}
