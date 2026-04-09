import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        UserService userService = new UserService();
        BankAccount account = new BankAccount("ACC123");

        List<Invoice> invoices = new ArrayList<>();
        invoices.add(new Invoice(1, 500));
        invoices.add(new Invoice(2, 300));
        invoices.add(new Invoice(3, 700));

        int choice;

        do {
            System.out.println("\n===== SMART PAY SYSTEM =====");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. View Profile");
            System.out.println("4. Deposit Money");
            System.out.println("5. Check Balance");
            System.out.println("6. Show Invoices");
            System.out.println("7. Pay Invoice");
            System.out.println("8. Show Transactions");
            System.out.println("9. Show All Users");
            System.out.println("10. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter username: ");
                    String u = sc.next();
                    System.out.print("Enter password: ");
                    String p = sc.next();
                    System.out.print("Enter email: ");
                    String e = sc.next();

                    userService.register(u, p, e);
                    break;

                case 2:
                    System.out.print("Enter username: ");
                    String lu = sc.next();
                    System.out.print("Enter password: ");
                    String lp = sc.next();

                    userService.login(lu, lp);
                    break;

                case 3:
                    userService.viewProfile();
                    break;

                case 4:
                    if (userService.getLoggedInUser() == null) {
                        System.out.println(" Please login first!");
                        break;
                    }

                    System.out.print("Enter amount: ");
                    double amt = sc.nextDouble();
                    account.deposit(amt);
                    break;

                case 5:
                    if (userService.getLoggedInUser() == null) {
                        System.out.println(" Please login first!");
                        break;
                    }

                    System.out.println("Balance: " + account.getBalance());
                    break;

                case 6:
                    if (userService.getLoggedInUser() == null) {
                        System.out.println(" Please login first!");
                        break;
                    }

                    for (Invoice inv : invoices) {
                        System.out.println("ID: " + inv.getId() +
                                " | Amount: " + inv.getAmount() +
                                " | Status: " + (inv.isPaid() ? "Paid" : "Unpaid"));
                    }
                    break;

                case 7:
                    if (userService.getLoggedInUser() == null) {
                        System.out.println(" Please login first!");
                        break;
                    }

                    System.out.print("Enter Invoice ID to pay: ");
                    int id = sc.nextInt();

                    boolean found = false;

                    for (Invoice inv : invoices) {
                        if (inv.getId() == id) {
                            PaymentService.payInvoice(account, inv);
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println(" Invoice not found!");
                    }
                    break;

                case 8:
                    if (userService.getLoggedInUser() == null) {
                        System.out.println(" Please login first!");
                        break;
                    }

                    account.showTransactions();
                    break;

                case 9:
                    userService.showAllUsers();
                    break;

                case 10:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 10);

        sc.close();
    }
}