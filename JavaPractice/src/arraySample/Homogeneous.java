package arraySample;

public class Homogeneous {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Object a[]= {1,2.5f,3,4,5,6,true,1461411727,"tester",'r'};
		
		for(int i=0;i<=a.length-1;i++)
		{
			System.out.println(a[i]);
		}
		for(Object aa:a)
		{
			System.out.println(aa);
		}

	}

}
