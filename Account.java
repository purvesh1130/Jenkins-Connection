public class Account {
    long accNum;
    double balance;
    Person accHolder;

    public void deposit(double amount);

    public void withdraw(double amount);

    public double getBalance()
    {
        return balance;
    }

    public long getAccNum() {
        return accNum;
    }
    public void setAccNum(long accNum) {
        this.accNum = accNum;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }
    public Person getAccHolder() {
        return accHolder;
    }
    public void setAccHolder(Person accHolder) {
        this.accHolder = accHolder;
    }
}

class Person
{
    String name;
    float age;
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public float getAge() {
        return age;
    }
    public void setAge(float age) {
        this.age = age;
    }
}

class SavingsAccount extends Account
{
    final double minBalance=500;

    @Override
    public void withdraw(double amount) {
        if(balance-amount>500){
            balance=balance-amount;
            System.out.println("Current Balance is :"+balance);
        }
        System.out.println("Balance is not sufficient...");
    }
}

class CurrentAccount extends Account
{
    double overdraftLimit;

    @Override
    public void withdraw(double amount) {
        if(amount>overdraftLimit)System.out.println("You have reached overdraft Limit..");
        else System.out.println("You have not reached overdraft limit...");
    }
}

class Demo4
{
    public static void main(String[] args) {
        Account a=new Account();

    }
}
