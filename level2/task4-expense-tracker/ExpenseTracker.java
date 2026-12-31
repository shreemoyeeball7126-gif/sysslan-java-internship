import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.List;
import java.util.Scanner;

public class ExpenseTracker {

    private static final Path FILE = Path.of("expenses.csv");
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n1. Add expense");
            System.out.println("2. View expenses");
            System.out.println("3. Show total");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            String choice = sc.nextLine().trim();

            if (choice.equals("1")) {
                addExpense();
            } else if (choice.equals("2")) {
                readExpenses(true);
            } else if (choice.equals("3")) {
                readExpenses(false);
            } else if (choice.equals("4")) {
                System.out.println("Goodbye!");
                break;
            } else {
                System.out.println("Invalid choice");
            }
        }
    }

    private static void addExpense() {
        System.out.print("Category: ");
        String category = sc.nextLine().trim();

        if (category.isEmpty() || category.contains(",")) {
            System.out.println("Category cannot be empty or contain a comma");
            return;
        }

        System.out.print("Amount: ");
        double amount;
        try {
            amount = Double.parseDouble(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Amount must be a number");
            return;
        }

        if (!Double.isFinite(amount) || amount <= 0) {
            System.out.println("Amount must be more than 0");
            return;
        }

        System.out.print("Description: ");
        String description = sc.nextLine().trim();

        String line = category + "," + amount + "," + description + System.lineSeparator();

        try {
            Files.writeString(FILE, line, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
            System.out.println("Expense saved");
        } catch (IOException e) {
            System.out.println("Could not save: " + e.getMessage());
        }
    }

    // showList true prints every expense, false prints only the total
    private static void readExpenses(boolean showList) {
        if (!Files.exists(FILE)) {
            System.out.println("No expenses yet");
            return;
        }

        try {
            List<String> lines = Files.readAllLines(FILE);
            double total = 0;

            for (String line : lines) {
                String[] parts = line.split(",", 3);
                if (parts.length < 3) {
                    continue; // skip blank or broken lines
                }

                double amount = Double.parseDouble(parts[1]);
                total += amount;

                if (showList) {
                    System.out.printf("%s | %.2f | %s%n", parts[0], amount, parts[2]);
                }
            }

            if (!showList) {
                System.out.printf("Total: %.2f%n", total);
            }
        } catch (IOException e) {
            System.out.println("Could not read: " + e.getMessage());
        }
    }
}
