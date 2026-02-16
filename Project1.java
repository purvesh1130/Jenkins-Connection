class Employee
{
    int empNo;
    String empName;
    String date;
    char designationCode;
    String deptName;
    int basic;
    int hra;
    int it;

    public Employee(int empNo, String empName, String date, char designationCode, String deptName, int basic, int hra,
            int it) {
        this.empNo = empNo;
        this.empName = empName;
        this.date = date;
        this.designationCode = designationCode;
        this.deptName = deptName;
        this.basic = basic;
        this.hra = hra;
        this.it = it;
    }
}

class InvalidID extends RuntimeException
{
    InvalidID(){}
    InvalidID(String s){super(s);}
}

public class Project1 {

    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Please provide an Employee ID.");
            return;
        }
        else if(Integer.parseInt(args[0])<100)
        {
            throw new InvalidID("ID is not vaild...");
        }
        Employee[] employees = {
            new Employee(1001, "Ashish", "01/04/2009", 'e', "R&D", 20000, 8000, 3000),
            new Employee(1002, "Sushma", "23/08/2012", 'c', "PM", 30000, 12000, 9000),
            new Employee(1003, "Rahul", "12/11/2008", 'k', "Acct", 10000, 8000, 1000),
            new Employee(1004, "Chahat", "29/01/2013", 'r', "Front Desk", 12000, 6000, 2000),
            new Employee(1005, "Ranjan", "16/07/2005", 'm', "Engg", 50000, 20000, 20000),
            new Employee(1006, "Suman", "01/01/2000", 'e', "Manufacturing", 23000, 9000, 4400),
            new Employee(1007, "Tanmay", "12/06/2006", 'c', "PM", 29000, 12000, 10000)
        };

        int x=Integer.parseInt(args[0]);
        Employee foundEmp=null;
        for(int i=0;i<employees.length;i++)
        {
            if(employees[i].empNo==x)
                {
                    foundEmp=employees[i];
                    break;
                }
        }

      if (foundEmp == null) {
            System.out.println("There is no employee with empid : " + x);
        } else {
            // 3. Variables for Designation and DA
            String designation = "";
            int da = 0;

            // 4. Switch-Case for Designation and DA calculation
            switch (foundEmp.designationCode) {
                case 'e':
                    designation = "Engineer";
                    da = 20000;
                    break;
                case 'c':
                    designation = "Consultant";
                    da = 32000;
                    break;
                case 'k':
                    designation = "Clerk";
                    da = 12000;
                    break;
                case 'r':
                    designation = "Receptionist";
                    da = 15000;
                    break;
                case 'm':
                    designation = "Manager";
                    da = 40000;
                    break;
            }

            // 5. Salary Calculation: Basic + HRA + DA - IT
            int salary = foundEmp.basic + foundEmp.hra + da - foundEmp.it;
// Simple Output
                System.out.println("Emp No. Emp Name Department Designation Salary");
                System.out.println(foundEmp.empNo + " " + foundEmp.empName + " " + foundEmp.deptName + " " + designation + " " + salary);
        }

    }
    
}
