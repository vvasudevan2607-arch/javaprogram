package arrayPractice;

public class SortingOrder2D {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a[][]= {{5,6,4,3,4},
				{3,6,8,4},
				{6,8,4}};
		System.out.println("Orginal array:"   );
		
		int temp=0;
		 	for(int i=0;i<a.length;i++) {
		 		for(int j=i+1;j<a.length;j++) {
		 			for(int k=j+1;k<a.length;k++) {
		 				for (int l=1;l<a.length;l++) {
		 					if(a[i][j]<a[k][l])
		 					{
		 						temp=a[i][j];
		 						a[i][j]=a[k][l];
		 						a[k][l]=temp;
		 					}
		 					
		 				}
		 				
		 				
		 					
		 				
		 			}
		 		}
		}
		 	for(int i=0;i<a.length;i++) {
		 		for(int j=0;j<a.length;j++) {
		 			System.out.println(a[i][j]  +"");
		 		}
		 		System.out.println();
		 	}
	}

}
