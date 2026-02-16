//outer -labelled loop
//		outer:
//		for(int i=0;i<2;i++)
//		{
//			for(int j=0;j<2;j++)
//			{
//				System.out.println("Hello");
//				continue outer;//it will continue with the outer loop
//			}
//				System.out.println("Hi");
//		}
//		System.out.println("End");
	import java.util.*;
class Student
{
   private String name;
   private int rollNo;
   private int marks;
   
   public void setName(String name)
   {
	   this.name=name;
   }
   
   public void setMarks(int marks)
   {
	   this.marks=marks;
   }
   public void setRollNo(int rollNo)
   {
	   this.rollNo=rollNo;
   }
   public int getMarks()
   {
	   return marks;
   }
   public int getRollNo()
   {
	   return rollNo;
   }
   public String getName()
   {
	   return name;
   }
   
}	

class demo
{
	public static void main(String ar[])
	{
	    Student s1=new Student();
	    Student s2=new Student();
	Student s[]={s1,s2};
	Scanner sc=new Scanner(System.in);
	
	for(int i=0;i<s.length;i++)
	{
		System.out.println("Enter Name : ");
		s[i].setName(sc.next());
		System.out.println("Enter RollNo : ");
		s[i].setRollNo(sc.nextInt());
		System.out.println("Enter Marks : ");
		s[i].setMarks(sc.nextInt());
	}
		
	for(Student s11:s)
	{
       System.out.println(s11.getName()+ ":" + s11.getMarks()+":"+s11.getRollNo());
	}

	}
}