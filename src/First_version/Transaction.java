package First_version;
//Transaction.java
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Transaction {
 private String id;
 private String description;
 private double amount;
 private Category category;
 private LocalDate date;
 private TransactionType type;
 
 public enum TransactionType {
     INCOME, EXPENSE
 }
 
 public Transaction(String description, double amount, Category category, TransactionType type) {
     this.id = generateId();
     this.description = description;
     this.amount = amount;
     this.category = category;
     this.type = type;
     this.date = LocalDate.now();
 }
 
 public Transaction(String id, String description, double amount, Category category, 
                   TransactionType type, LocalDate date) {
     this.id = id;
     this.description = description;
     this.amount = amount;
     this.category = category;
     this.type = type;
     this.date = date;
 }
 
 private String generateId() {
     return "TXN" + System.currentTimeMillis();
 }
 
 // Getters and Setters
 public String getId() { return id; }
 public String getDescription() { return description; }
 public void setDescription(String description) { this.description = description; }
 public double getAmount() { return amount; }
 public void setAmount(double amount) { this.amount = amount; }
 public Category getCategory() { return category; }
 public void setCategory(Category category) { this.category = category; }
 public LocalDate getDate() { return date; }
 public void setDate(LocalDate date) { this.date = date; }
 public TransactionType getType() { return type; }
 public void setType(TransactionType type) { this.type = type; }
 
 @Override
 public String toString() {
     DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
     return String.format("%-12s | %-20s | %-15s | %8.2f | %s", 
                        id, description, category.getName(), amount, date.format(formatter));
 }
 
 public String toFileString() {
     return String.join(",", 
                       id, 
                       description, 
                       String.valueOf(amount), 
                       category.getName(), 
                       type.name(), 
                       date.toString());
 }
 
 public static Transaction fromFileString(String line, java.util.List<Category> categories) {
     String[] parts = line.split(",");
     if (parts.length != 6) return null;
     
     Category category = categories.stream()
                                .filter(c -> c.getName().equals(parts[3]))
                                .findFirst()
                                .orElse(new Category(parts[3]));
     
     return new Transaction(
         parts[0], // id
         parts[1], // description
         Double.parseDouble(parts[2]), // amount
         category,
         TransactionType.valueOf(parts[4]), // type
         LocalDate.parse(parts[5]) // date
     );
 }
}