import java.util.Scanner;

public class EmployeeImpl {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        
        int id;
        String name;
        String dept;
        double sal;
        char gender;

    if(size>0){
    for(int i=1;i<=size;i++)
     {   System.out.println("\t How many Employees you want to generate...");
        int size=sc.nextInt();
        System.out.println("Enter Employee name...");
        name=sc.next();
        System.out.println("Enter Employee Department...");
        dept=sc.next();
        System.out.println("Enter Employee Salary...");
        sal=sc.next();
        System.out.println("Enter Employee Gender...");
        gender=sc.next().charAt(0);
        System.out.println();
    }
        Employee emp1=new Employee();
        emp1.displayEmpInfo();
    }
    else{
        System.out.println();
        System.out.println("Employee size must be greater than zero...");   
    }
    
}
