import java.util.ArrayList;
import java.util.List;

public class ExpenseManager {

    private final List<Expense> expenses = new ArrayList<>();
    private int nextId = 1;

    public List<Expense> searchExpenses(String keyword) {
        return expenses.stream()
                .filter(expense -> expense.getCategory()
                        .toLowerCase()
                        .contains(keyword.toLowerCase()))
                .toList();
    }

    public void addExpense(String title, double amount, String category) {
        if (title == null || title.isBlank() || amount <= 0) {
            throw new IllegalArgumentException("Invalid expense details");
        }

        expenses.add(new Expense(nextId++, title, amount, category));
        System.out.println("Expense added successfully!");
    }

    public void deleteExpense(int id) {
        boolean removed = expenses.removeIf(e -> e.getId() == id);

        if (!removed) {
            System.out.println("Expense not found.");
        }
    }

    public void showExpenses() {
        expenses.forEach(System.out::println);
    }

    public double calculateTotal() {
        return expenses.stream()
                .mapToDouble(Expense::getAmount)
                .sum();
    }

    public double getTotalExpenses() {
        return expenses.stream()
                .mapToDouble(Expense::getAmount)
                .sum();
    }

    public void updateExpense(int id, String title, double amount, String category) {
        for (Expense expense : expenses) {
            if (expense.getId() == id) {
                expenses.remove(expense);
                expenses.add(new Expense(id, title, amount, category));
                return;
            }
        }
        System.out.println("Expense not found.");
    }
}