import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        ExpenseManager manager = new ExpenseManager();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Smart Expense Tracker ---");
            System.out.println("1. Add Income");
            System.out.println("2. Add Expense");
            System.out.println("3. View All");
            System.out.println("4. Monthly Summary");
            System.out.println("5. Search by Category");
            System.out.println("6. Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 6) break;

            switch (choice) {
                case 1:
                case 2:
                    System.out.print("Category: ");
                    String category = sc.nextLine();
                    System.out.print("Amount: ");
                    double amount = sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Date: ");
                    String date = sc.nextLine();

                    String type = (choice == 1) ? "Income" : "Expense";
                    manager.addExpense(new Expense(type, category, amount, date));
                    break;

                case 3:
                    manager.showAll();
                    break;

                case 4:
                    manager.monthlySummary();
                    break;

                case 5:
                    System.out.print("Enter category: ");
                    manager.searchByCategory(sc.nextLine());
                    break;

                default:
                    System.out.println("Invalid option");
            }
        }
    }
}
