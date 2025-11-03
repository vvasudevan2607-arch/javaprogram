 package com.java.basics;

public class ReturnMethod 
{
	public static int mul(int a,int b,int c)
	{
		return a*b*c;
	}
	
	public static int div(int a,int b)
	{
		return a/b;	
	}
	public int sub(int a,int b)
	{
		return a-b;
	}
	
    public static void main(String[] args) {
		// TODO Auto-generated method stub
    	int mulvalue = mul(2,5,5);
    	System.out.println("multiple method value "+mulvalue);
    	int divvalue = div(15,3);
    	System.out.println("divided method value "+divvalue);
    	int subvalue = new ReturnMethod().sub(10-4);
    	System.out.println("sub method value "+subvalue);
    	
	}

	private int sub(int i) {
		// TODO Auto-generated method stub
		return 0;
	}

}
