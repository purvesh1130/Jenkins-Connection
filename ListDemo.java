import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ListDemo {

    public static void main(String[] args) {

        List<String> list = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        while (true) {   
            System.out.println("\n----------------------------------------");
            System.out.println("1. Insert");
            System.out.println("2. Search");
            System.out.println("3. Delete");
            System.out.println("4. Display");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int n = sc.nextInt();

            switch (n) {

                case 1:
                    System.out.print("Enter Item to be inserted: ");
                    String addItem = sc.next();
                    list.add(addItem);
                    System.out.println("Item Added...");
                    break;

                case 2:
                    System.out.print("Enter Item to be searched: ");
                    String searchItem = sc.next();

                    if (list.contains(searchItem))
                        System.out.println("Item is present...");
                    else
                        System.out.println("Item is not present...");
                    break;

                case 3:
                    System.out.print("Enter item to be deleted: ");
                    String delItem = sc.next();

                    if (list.remove(delItem))
                        System.out.println("Item Deleted...");
                    else
                        System.out.println("Item not found...");
                    break;

                case 4:
                    System.out.println("Displaying Elements...");
                    if (list.isEmpty())
                        System.out.println("List is empty");
                    else
                        for (String s : list)
                            System.out.println(s);
                    break;

                case 5:
                    System.out.println("Exiting...");
                    sc.close();
                    return;  

                default:
                    System.out.println("Invalid Choice...");
            }
        }
    }
}
