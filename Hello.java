class A
{
byte a;
	short b;
	int c;
	long d;
	float e;
	double f;
	char g;
	String h;
public void printDefaultValues()
{
		
	System.out.println("-------------------------------------------------------------------------");
	System.out.println("Byte ="+a);
	System.out.println("Short ="+b);
	System.out.println("Integer ="+c);
	System.out.println("Long ="+d);
	System.out.println("Float ="+e);
	System.out.println("Double ="+f);
	System.out.println("Char ="+g);
	System.out.println("String ="+h);
	System.out.println("-------------------------------------------------------------------------");
}

public void prime(int n)
{int c=1;
	for(int i=2;i<=n/2;i++)
	{
	if(n%i==0){c=2;}
	}
	
	if(c==1)
	System.out.println(n+" is Prime");
else System.out.println(n+" is Not Prime");
	System.out.println("-------------------------------------------------------------------------");

}

public void average(int n[])
{
	int sum=0;
	for(int i=0;i<n.length;i++)sum=sum+n[i];
	System.out.println("Average = "+sum/n.length);
	System.out.println("-------------------------------------------------------------------------");
}

public void ie()
{
	byte b=10;
	int i=130;
	
	System.out.println("Before Expliciting= "+b);
	b=(byte)i;
	System.out.println("After Expliciting= "+b);
	
}

}

class Hello
{
   public static void main(String args[])
   {
	   A a=new A();
	   a.printDefaultValues();
	   a.prime(7);
	   a.average(new int[]{1,2,3,4,5,6,7,8,9,10});
	   a.ie();
	System.out.println("-------------------------------------------------------------------------");
	   
   }	   
}