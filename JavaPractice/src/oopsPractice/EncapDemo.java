package oopsPractice;

public class EncapDemo {
	
	private String studentName;
	private String studentId;
	private String studentAdd;
	private String studentGender;
	private String studentRollNum;
	
	public void studentName()
	{
		System.out.println(studentName);
	}
	public void studentName(String studentName)
	{
		  this.studentName=studentName;
	}
	public void studentId()
	{
		System.out.println(studentId);
	}
	public void studentId(String studentId)
	{
		this.studentId=studentId;
	}
	public void studentAdd()
	{
		System.out.println(studentAdd);
	}
	public void studentAdd(String studentAdd)
	{
		this.studentAdd=studentAdd;
	}
	public void studentGender()
	{
		System.out.println(studentGender);
	}
	public void studentGender(String studentGender)
	{
		this.studentGender=studentGender;
	}
	public void studentRollNum()
	{
		System.out.println(studentRollNum);
	}
	public void studentRollNum(String studentRollNum)
	{
		this.studentRollNum=studentRollNum;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
