package string.demo;

public class StringDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String temp="";
		String s=("Testing Devleper");
		for(int i=s.length()-1;i>=0;i--) {
			char c=s.charAt(i);
			temp=temp+c;
			s=temp;
		}
		System.out.println(s);
		}
	}


