package javapractice;

public class ArrayDeclaration {

	public static void main(String[] args) {
		// TODO Auto-generated method 
		
		
		int array[][]= {{1,2,5,7,9},
		                {8,6,9,0,4},
		                {5,7,8},  
		                {1,4},
		                {5,7,9},
		                {7,5,6}};
		
		int rowsize=array.length-1;
		System.out.println("row size="  +rowsize);
		
		for(int i=0;i<=rowsize;i++)
		{
			int columnsize=array[i].length-1;
		System.out.println("columnsize="   +columnsize);
		for(int j=0;j<=columnsize;j++)
		{
			System.out.println(array[i][j]);
		}
		}
	}
}

		
		

		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
