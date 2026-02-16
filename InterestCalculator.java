import java.util.Scanner;

abstract class Account {
    double amount;
    double interestRate;

    abstract double calculateInterest();
}

class SBAccount extends Account {
    String type; // Normal or NRI

    @Override
    double calculateInterest() {
        interestRate = type.equalsIgnoreCase("NRI") ? 6 : 4;
        return (amount * interestRate) / 100;
    }
}

class FDAccount extends Account {
    int noOfDays;
    int ageOfACHolder;

    @Override
    double calculateInterest() {
        if (amount < 10000000) { // Below 1 Crore
            if (noOfDays >= 7 && noOfDays <= 14) interestRate = (ageOfACHolder >= 60) ? 5.00 : 4.50;
            else if (noOfDays <= 29) interestRate = (ageOfACHolder >= 60) ? 5.25 : 4.75;
            else if (noOfDays <= 45) interestRate = (ageOfACHolder >= 60) ? 6.00 : 5.50;
            else if (noOfDays <= 60) interestRate = (ageOfACHolder >= 60) ? 7.50 : 7.00;
            else if (noOfDays <= 184) interestRate = (ageOfACHolder >= 60) ? 8.00 : 7.50;
            else interestRate = (ageOfACHolder >= 60) ? 8.50 : 8.00;
        } else { // Above 1 Crore
            if (noOfDays >= 7 && noOfDays <= 14) interestRate = 6.50;
            else if (noOfDays <= 29) interestRate = 6.75;
            else if (noOfDays <= 45) interestRate = 6.75;
            else if (noOfDays <= 60) interestRate = 8.00;
            else if (noOfDays <= 184) interestRate = 8.50;
            else interestRate = 10.00;
        }
        return (amount * interestRate) / 100;
    }
}

class RDAccount extends Account {
    int noOfMonths;
    double monthlyAmount;
    int ageOfACHolder;

    @Override
    double calculateInterest() {
        if (noOfMonths <= 6) interestRate = (ageOfACHolder >= 60) ? 8.00 : 7.50;
        else if (noOfMonths <= 9) interestRate = (ageOfACHolder >= 60) ? 8.25 : 7.75;
        else if (noOfMonths <= 12) interestRate = (ageOfACHolder >= 60) ? 8.50 : 8.00;
        else if (noOfMonths <= 15) interestRate = (ageOfACHolder >= 60) ? 8.75 : 8.25;
        else if (noOfMonths <= 18) interestRate = (ageOfACHolder >= 60) ? 9.00 : 8.50;
        else interestRate = (ageOfACHolder >= 60) ? 9.25 : 8.75;
        
        return (amount * interestRate) / 100;
    }
}

class InvalidInputException extends Exception {
    public InvalidInputException(String message) {
        super(message);
    }
}

public class InterestCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\nSelect the option:\n1. Interest Calculator – SB\n2. Interest Calculator – FD\n3. Interest Calculator – RD\n4. Exit");
            int choice = sc.nextInt();

            try {
                if (choice == 4) break;
                
                switch (choice) {
                    case 1:
                        SBAccount sb = new SBAccount();
                        System.out.println("Enter the Average amount:");
                        sb.amount = sc.nextDouble();
                        if (sb.amount < 0) throw new InvalidInputException("Invalid amount.");
                        System.out.println("Enter Account Type (Normal/NRI):");
                        sb.type = sc.next();
                        System.out.println("Interest gained: Rs. " + sb.calculateInterest());
                        break;

                    case 2:
                        FDAccount fd = new FDAccount();
                        System.out.println("Enter FD amount:");
                        fd.amount = sc.nextDouble();
                        System.out.println("Enter number of days:");
                        fd.noOfDays = sc.nextInt();
                        System.out.println("Enter your age:");
                        fd.ageOfACHolder = sc.nextInt();
                        
                        if (fd.amount < 0 || fd.noOfDays < 0 || fd.ageOfACHolder < 0)
                            throw new InvalidInputException("Invalid values. Please enter correct values.");
                        
                        System.out.println("Interest gained: Rs. " + fd.calculateInterest());
                        break;

                    case 3:
                        RDAccount rd = new RDAccount();
                        System.out.println("Enter monthly amount:");
                        rd.monthlyAmount = sc.nextDouble();
                        rd.amount = rd.monthlyAmount * 12; // Example simplified principal
                        System.out.println("Enter number of months:");
                        rd.noOfMonths = sc.nextInt();
                        System.out.println("Enter your age:");
                        rd.ageOfACHolder = sc.nextInt();
                        
                        if (rd.monthlyAmount < 0 || rd.noOfMonths < 0)
                            throw new InvalidInputException("Invalid values.");
                            
                        System.out.println("Interest gained: Rs. " + rd.calculateInterest());
                        break;

                    default:
                        System.out.println("Invalid choice.");
                }
            } catch (InvalidInputException e) {
                System.out.println(e.getMessage());
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
                sc.nextLine(); // Clear buffer
            }
        }
        sc.close();
    }
}