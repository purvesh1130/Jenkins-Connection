class Person
{
	private String name;
	private int age;
	private String city;
	
public Person()
{
System.out.println("Cons...");
}

public Person(String name)
{
this();
System.out.println("Name...");
}

public Person(int age)
{
this("Amit");
System.out.println("Age...");
}

public Person(String name,int age,String city)
{
	this.name=name;
	this.age=age;
	this.city=city;
}
    public String toString()
    {
        return "Name: " + name + ", Age: " + age + ", City: " + city;
    }
}

class PPerson
{
	public static void main(String ar[])
	{
		Person p1=new Person("Purvesh",21,"Indore");
		Person p2=new Person("mh",21,"Delhi");
		Person p3=new Person("ak",21,"Mumbai");
		Person p4=new Person("os",21,"Pune");
		Person p5=new Person("pc",21,"Hyderabad");
		
		Person p[]={p1,p2,p3,p4,p5};
		
		for(Person g:p)
		{
			System.out.println(g.toString());
		}
	}
}