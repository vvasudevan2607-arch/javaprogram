package arrayPractice;

public class DuplicateArrayDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[]a= {2,3,4,5,2,4,3,2,7,8};
		System.out.println("duplicate elements are");
		
		for(int i=0;i<a.length;i++) {
			for(int j=i+1;j<a.length;j++){
				if(a[i]==a[j]) {
					System.out.println(a[i]);
		
				}
			}
		}
	}

}
