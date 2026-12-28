import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ExpenseManager manager = new ExpenseManager();

        while (true) {
            System.out.println("\n===== EXPENSE TRACKER =====");
            System.out.println("1. Add Expense");
            System.out.println("2. View Expenses");
            System.out.println("3. Delete Expense");
            System.out.println("4. Update Expense");
            System.out.println("5. Calculate Total");
            System.out.println("6. Exit");

            System.out.print("Choice: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1 -> {
                    System.out.print("Title: ");
                    String title = sc.nextLine();

                    System.out.print("Amount: ");
                    double amount = Double.parseDouble(sc.nextLine());

                    System.out.print("Category: ");
                    String category = sc.nextLine();

                    manager.addExpense(title, amount, category);
                }

                case 2 -> manager.showExpenses();

                case 3 -> {
                    System.out.print("Expense ID: ");
                    manager.deleteExpense(Integer.parseInt(sc.nextLine()));
                }

                case 4 -> {
                    System.out.print("ID: ");
                    int id = Integer.parseInt(sc.nextLine());

                    System.out.print("New title: ");
                    String title = sc.nextLine();

                    System.out.print("New amount: ");
                    double amount = Double.parseDouble(sc.nextLine());

                    System.out.print("New category: ");
                    String category = sc.nextLine();

                    manager.updateExpense(id, title, amount, category);
                }

                case 5 -> System.out.println("Total: ₹" + manager.calculateTotal());

                case 6 -> {
                    sc.close();
                    return;
                }

                default -> System.out.println("Invalid choice.");
            }
        }
    }
}