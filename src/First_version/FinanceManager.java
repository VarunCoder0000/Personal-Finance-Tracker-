package First_version;
//FinanceManager.java
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.*;
import java.util.stream.Collectors;

public class FinanceManager {
 private ArrayList<Transaction> transactions;
 private ArrayList<Category> categories;
 private FileManager fileManager;
 
 public FinanceManager() {
     this.transactions = new ArrayList<>();
     this.categories = new ArrayList<>();
     this.fileManager = new FileManager();
     
     // Initialize default categories first
     initializeDefaultCategories();
     
     // Then load data (this will add to existing categories if file exists)
     loadData();
 }
 
 private void initializeDefaultCategories() {
     categories.add(new Category("Food", "Food and dining expenses"));
     categories.add(new Category("Transportation", "Travel and commuting costs"));
     categories.add(new Category("Entertainment", "Movies, games, and fun activities"));
     categories.add(new Category("Utilities", "Electricity, water, internet bills"));
     categories.add(new Category("Healthcare", "Medical expenses"));
     categories.add(new Category("Salary", "Monthly salary income"));
     categories.add(new Category("Freelance", "Freelance work income"));
     categories.add(new Category("Other", "Miscellaneous transactions"));
 }
 
 public void addTransaction(String description, double amount, String categoryName, 
                          Transaction.TransactionType type) {
     Category category = findOrCreateCategory(categoryName);
     Transaction transaction = new Transaction(description, amount, category, type);
     transactions.add(transaction);
     System.out.println("Transaction added successfully!");
 }
 
 private Category findOrCreateCategory(String categoryName) {
     return categories.stream()
                     .filter(c -> c.getName().equalsIgnoreCase(categoryName))
                     .findFirst()
                     .orElseGet(() -> {
                         Category newCategory = new Category(categoryName);
                         categories.add(newCategory);
                         return newCategory;
                     });
 }
 
 public void displayAllTransactions() {
     if (transactions.isEmpty()) {
         System.out.println("No transactions found.");
         return;
     }
     
     System.out.println("\n" + "=".repeat(80));
     System.out.println("                           ALL TRANSACTIONS");
     System.out.println("=".repeat(80));
     System.out.printf("%-12s | %-20s | %-15s | %8s | %s%n", 
                      "ID", "Description", "Category", "Amount", "Date");
     System.out.println("-".repeat(80));
     
     for (Transaction transaction : transactions) {
         String amountStr = (transaction.getType() == Transaction.TransactionType.INCOME ? "+" : "-") 
                           + String.format("%.2f", transaction.getAmount());
         System.out.printf("%-12s | %-20s | %-15s | %8s | %s%n",
                         transaction.getId(),
                         transaction.getDescription(),
                         transaction.getCategory().getName(),
                         amountStr,
                         transaction.getDate());
     }
     System.out.println("=".repeat(80));
 }
 
 public void displayMonthlySummary(int year, int month) {
     YearMonth yearMonth = YearMonth.of(year, month);
     List<Transaction> monthlyTransactions = transactions.stream()
             .filter(t -> YearMonth.from(t.getDate()).equals(yearMonth))
             .collect(Collectors.toList());
     
     if (monthlyTransactions.isEmpty()) {
         System.out.println("No transactions found for " + yearMonth.getMonth() + " " + year);
         return;
     }
     
     double totalIncome = monthlyTransactions.stream()
             .filter(t -> t.getType() == Transaction.TransactionType.INCOME)
             .mapToDouble(Transaction::getAmount)
             .sum();
     
     double totalExpenses = monthlyTransactions.stream()
             .filter(t -> t.getType() == Transaction.TransactionType.EXPENSE)
             .mapToDouble(Transaction::getAmount)
             .sum();
     
     System.out.println("\n" + "=".repeat(60));
     System.out.println("         MONTHLY SUMMARY - " + yearMonth.getMonth() + " " + year);
     System.out.println("=".repeat(60));
     System.out.printf("Total Income:    $%10.2f%n", totalIncome);
     System.out.printf("Total Expenses:  $%10.2f%n", totalExpenses);
     System.out.printf("Net Balance:     $%10.2f%n", (totalIncome - totalExpenses));
     System.out.println("-".repeat(60));
     
     // Category-wise breakdown
     Map<String, Double> incomeByCategory = monthlyTransactions.stream()
             .filter(t -> t.getType() == Transaction.TransactionType.INCOME)
             .collect(Collectors.groupingBy(
                 t -> t.getCategory().getName(),
                 Collectors.summingDouble(Transaction::getAmount)));
     
     Map<String, Double> expensesByCategory = monthlyTransactions.stream()
             .filter(t -> t.getType() == Transaction.TransactionType.EXPENSE)
             .collect(Collectors.groupingBy(
                 t -> t.getCategory().getName(),
                 Collectors.summingDouble(Transaction::getAmount)));
     
     if (!incomeByCategory.isEmpty()) {
         System.out.println("\nINCOME BY CATEGORY:");
         incomeByCategory.entrySet().stream()
                 .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                 .forEach(entry -> System.out.printf("  %-20s: $%8.2f%n", 
                                                    entry.getKey(), entry.getValue()));
     }
     
     if (!expensesByCategory.isEmpty()) {
         System.out.println("\nEXPENSES BY CATEGORY:");
         expensesByCategory.entrySet().stream()
                 .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                 .forEach(entry -> System.out.printf("  %-20s: $%8.2f%n", 
                                                    entry.getKey(), entry.getValue()));
     }
     System.out.println("=".repeat(60));
 }
 
 public void displayCurrentBalance() {
     double totalIncome = transactions.stream()
             .filter(t -> t.getType() == Transaction.TransactionType.INCOME)
             .mapToDouble(Transaction::getAmount)
             .sum();
     
     double totalExpenses = transactions.stream()
             .filter(t -> t.getType() == Transaction.TransactionType.EXPENSE)
             .mapToDouble(Transaction::getAmount)
             .sum();
     
     System.out.println("\n" + "=".repeat(40));
     System.out.println("         CURRENT BALANCE");
     System.out.println("=".repeat(40));
     System.out.printf("Total Income:    $%10.2f%n", totalIncome);
     System.out.printf("Total Expenses:  $%10.2f%n", totalExpenses);
     System.out.printf("Current Balance: $%10.2f%n", (totalIncome - totalExpenses));
     System.out.println("=".repeat(40));
 }
 
 public void displayCategories() {
     System.out.println("\nAVAILABLE CATEGORIES:");
     System.out.println("-".repeat(40));
     for (int i = 0; i < categories.size(); i++) {
         System.out.printf("%2d. %s%n", (i + 1), categories.get(i));
     }
     System.out.println("-".repeat(40));
 }
 
 public void saveData() {
     try {
         fileManager.saveTransactions(transactions);
         fileManager.saveCategories(categories);
         System.out.println("Data saved successfully!");
     } catch (Exception e) {
         System.err.println("Error saving data: " + e.getMessage());
     }
 }
 
 public void loadData() {
     try {
         // Load categories from file and add only new ones
         ArrayList<Category> loadedCategories = fileManager.loadCategories();
         for (Category loadedCategory : loadedCategories) {
             if (!categories.contains(loadedCategory)) {
                 categories.add(loadedCategory);
             }
         }
         
         // Load transactions
         ArrayList<Transaction> loadedTransactions = fileManager.loadTransactions(categories);
         transactions.addAll(loadedTransactions);
     } catch (Exception e) {
         System.err.println("Error loading data: " + e.getMessage());
     }
 }
 
 public ArrayList<Category> getCategories() {
     return categories;
 }
 
 public int getTransactionCount() {
     return transactions.size();
 }
}