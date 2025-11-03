package com.java.basics;

public class ArgumentsMethod {
	
	public static void add(int a,int b,int c)
	{
		System.out.println("add of three numbers "+(a+b+c));
	}
	public static void sub(int a,int b,int c)
	{
		System.out.println("sub of three numbers "+(a-b-c));
	}
	public void mul(int a,int b,int c)
	{
		System.out.println("mul of three numbers "+(a*b*c));
	}
	public void div(int a,int b,int c)
	{
		System.out.println("div of three numbers "+(a/b/c));
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		add(10,10,10);
		sub(10,4,3);
		new ArgumentsMethod().mul(5,5,5);
		new ArgumentsMethod().div(50,20,10);
	}

}
