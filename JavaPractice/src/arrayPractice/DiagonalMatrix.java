package arrayPractice;

public class DiagonalMatrix {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a[][]= {{1,2,3},
				    {4,5,6},
				    {7,8,9}};
		
		int rowsize=a.length-1;
		for(int i=0;i<a.length;i++) {
			System.out.println(a[i][rowsize-1]);
		}
	}

}
