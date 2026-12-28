import java.time.LocalDate;

public class Expense {
    private String neccessory;
    private int id;
    private String title;
    private double amount;
    private String category;
    private LocalDate date;

    public Expense(int id, String title, double amount, String category) {
        this.id = id;
        this.title = title;
        this.amount = amount;
        this.category = category;
        this.date = LocalDate.now();
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public double getAmount() { return amount; }
    public String getCategory() { return category; }
    public LocalDate getDate() { return date; }

    @Override
    public String toString() {
        return id + " | " + title + " | ₹" + amount +
                " | " + category + " | " + date;
    }
}