class Calculator
{
   public int calculateSum(int n)
   {
    int sum=0;
	
	for(int i=1;i<=n;i++)
	{
	  if(i%3==0 || i%5==0)
	  {
	     sum=sum+i;
	  }
	}
    return sum;		
   }
   
   public int calculateDifference(int n)
   {
	   int sq=1;
	   int sum=0;
	   for(int i=0;i<=n;i++)
	   {
		   sq=sq+(i*i);
		   sum=sum+i;
	   }
	   return sq-sum;
   }
   
   public boolean checkNumber(int n)
   {
	   String s=""+n;
	   
	   for(int i=1;i<s.length();i++)
	   {
		   if(s.charAt(i)<s.charAt(i-1))return false;
	   }
	   return true;
   }
}


class Demo1
{
public static void main(String args[])
{
   Calculator c=new Calculator();
   int n=c.calculateSum(10);
   int n1=c.calculateDifference(3);
   System.out.println("Sum="+n);
   System.out.println("Diff="+n1);
   if(c.checkNumber(122))
   System.out.println("Increasing number");
   else 
   System.out.println("Not Increasing number");
}
}