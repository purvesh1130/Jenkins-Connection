class Animal
{
	public void eat()
	{
		System.out.println("Animal eat...");
	}
}

class Dog extends Animal
{
	public void eat()
	{
		System.out.println("Dog eat...");
	}
	public void bark()
	{
		System.out.println("Dog bark...");
	}
}
class demo2
{
	public static void main(String args[])
	{
         Animal obj=new Dog();
         //((Dog)obj).bark();	 
		 ((Animal)obj).eat();
		 
	}
}