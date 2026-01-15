public class Expense {
    private String type;      // Income or Expense
    private String category;
    private double amount;
    private String date;

    public Expense(String type, String category, double amount, String date) {
        this.type = type;
        this.category = category;
        this.amount = amount;
        this.date = date;
    }

    public String toFileString() {
        return type + "," + category + "," + amount + "," + date;
    }

    public static Expense fromFileString(String line) {
        String[] data = line.split(",");
        return new Expense(data[0], data[1],
                Double.parseDouble(data[2]), data[3]);
    }

    public String getType() { return type; }
    public String getCategory() { return category; }
    public double getAmount() { return amount; }
}
