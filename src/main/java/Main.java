import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main
{
    private final Scanner scanner = new Scanner(System.in);
    private final Map<String, Customer> customerDatabase = new HashMap<>();

    public static void main(String[] args)
    {
        new Main().run();
    }

    private void run()
    {
        boolean isRunning = true;
        while (isRunning)
        {
            startMenu();
            String userInput = scanner.nextLine();

            switch (Integer.parseInt(userInput))
            {
                case 1:
                    addCustomer();
                    break;

                case 2:
                    addEmail();
                    break;

                case 5:
                    showCustomersById();
                    break;

                case 6:
                    listAllCustomers();
                    break;

                case 0:
                    isRunning = false;
                    break;
            }
        }
    }

    private void startMenu()
    {
        System.out.println("-----------------------------");
        System.out.println("Main menu");
        System.out.println("1: Add customer");
        System.out.println("2: Add email to customer");
        System.out.println("3: Add tag to customer");
        System.out.println("4: Add notes to customer");
        System.out.println("5: Show customer by ID");
        System.out.println("6: List all customer");
        System.out.println("0: Exit program");
        System.out.print("Choice: ");
    }

    private void addCustomer()
    {
        System.out.print("Enter customer name: ");
        String customerName = scanner.nextLine().trim();

       while (true)
       {
           System.out.print("Enter customer ID: ");
           String customerId = scanner.nextLine().trim();

           if (!findCustomer(customerId))
           {
               System.out.println("ID set");
               customerDatabase.put(customerId, new Customer(customerId, customerName));
               break;
           }
           else
           {
               System.out.println("ID already in use");
           }
       }
    }

    private void addEmail()
    {
        while (true)
        {
            System.out.print("Enter customer ID: ");
            String customerId = scanner.nextLine().trim();

            if (findCustomer(customerId))
            {
                System.out.print("Enter customer E-mail: ");
                String customerEmail = scanner.nextLine().trim();

                Customer selectedCustomer = customerDatabase.get(customerId);
                selectedCustomer.addEmail(customerEmail);
                break;
            }
            else
            {
                System.out.println("Customer not found");
                break;
            }
        }
    }

    private void addTag()
    {
        while (true)
        {
            System.out.print("Enter customer ID: ");
            String customerId = scanner.nextLine().trim();

            if (customerDatabase.containsKey(customerId))
            {
                Customer selectedCustomer = customerDatabase.get(customerId);

                System.out.println("Customer found");
                System.out.print("Enter customer E-mail: ");
                String customerEmail = scanner.nextLine().trim();

                customerDatabase.put(customerId, selectedCustomer);
                return;
            }
            else
            {
                System.out.println("ID not found, please try another ID :)");
            }
        }
    }

    private void addNotes()
    {

    }

    private void showCustomersById()
    {
        System.out.print("Enter customer ID: ");
        String customerID = scanner.nextLine();
        Customer selecterCustomer = customerDatabase.get(customerID);
        System.out.println(selecterCustomer.printAllInfo());
    }

    private void listAllCustomers()
    {
        for (Customer c : customerDatabase.values())
        {
            System.out.println(c.toString());
        }
    }

    private boolean findCustomer(String customerId)
    {
        if (customerDatabase.containsKey(customerId))
        {
            return true;
        }
        else
        {
            return false;
        }
    }
}
