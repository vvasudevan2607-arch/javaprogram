package com.java.basics;

public class Marks {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
         int marks=85;
		
		if((marks<=100)&&(marks>=91))
		{
			System.out.println("Grade A");
		}
		else
		if((marks<=90)&&(marks>=81))
		{
			System.out.println("Grade B");
		}
		else
		if((marks<=80)&&(marks>=71))
		{
			System.out.println("Grade c");
		}
		else
		if((marks<=70)&&(marks>=61))
		{
			System.out.println("Grade D");
		}
		else
		{
			System.out.println("Fail");
		}

	}

}
