import java.io.*;
import java.util.*;

public class ExpenseManager {

    private List<Expense> expenses = new ArrayList<>();
    private final String FILE_NAME = "expenses.txt";

    public ExpenseManager() {
        loadFromFile();
    }

    public void addExpense(Expense e) {
        expenses.add(e);
        saveToFile();
    }

    public void showAll() {
        for (Expense e : expenses) {
            System.out.println(e.getType() + " | " +
                    e.getCategory() + " | " +
                    e.getAmount());
        }
    }

    public void monthlySummary() {
        double income = 0, expense = 0;
        for (Expense e : expenses) {
            if (e.getType().equalsIgnoreCase("Income"))
                income += e.getAmount();
            else
                expense += e.getAmount();
        }
        System.out.println("Total Income: " + income);
        System.out.println("Total Expense: " + expense);
        System.out.println("Balance: " + (income - expense));
    }

    public void searchByCategory(String category) {
        for (Expense e : expenses) {
            if (e.getCategory().equalsIgnoreCase(category)) {
                System.out.println(e.getType() + " | " +
                        e.getAmount());
            }
        }
    }

    private void saveToFile() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Expense e : expenses) {
                pw.println(e.toFileString());
            }
        } catch (IOException e) {
            System.out.println("Error saving file");
        }
    }

    private void loadFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (Scanner sc = new Scanner(file)) {
            while (sc.hasNextLine()) {
                expenses.add(Expense.fromFileString(sc.nextLine()));
            }
        } catch (Exception e) {
            System.out.println("Error loading file");
        }
    }
}
