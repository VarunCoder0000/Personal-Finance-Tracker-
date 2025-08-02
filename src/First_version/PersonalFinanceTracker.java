package First_version;
//PersonalFinanceTracker.java
import java.time.LocalDate;
import java.util.Scanner;

public class PersonalFinanceTracker {
 private static FinanceManager financeManager;
 private static Scanner scanner;
 
 public static void main(String[] args) {
     try {
         financeManager = new FinanceManager();
         scanner = new Scanner(System.in);
         
         System.out.println("Welcome to Personal Finance Tracker!");
         System.out.println("====================================");
         
         boolean running = true;
         while (running) {
             displayMenu();
             int choice = getIntInput("Enter your choice: ");
             
             switch (choice) {
                 case 1:
                     addIncomeTransaction();
                     break;
                 case 2:
                     addExpenseTransaction();
                     break;
                 case 3:
                     financeManager.displayAllTransactions();
                     break;
                 case 4:
                     displayMonthlySummary();
                     break;
                 case 5:
                     financeManager.displayCurrentBalance();
                     break;
                 case 6:
                     financeManager.displayCategories();
                     break;
                 case 7:
                     financeManager.saveData();
                     break;
                 case 8:
                     financeManager.saveData();
                     System.out.println("Thank you for using Personal Finance Tracker!");
                     running = false;
                     break;
                 default:
                     System.out.println("Invalid choice. Please try again.");
                     break;
             }
             
             if (running) {
                 System.out.println("\nPress Enter to continue...");
                 scanner.nextLine();
             }
         }
         
         scanner.close();
     } catch (Exception e) {
         System.err.println("An error occurred: " + e.getMessage());
         e.printStackTrace();
     }
 }
 
 private static void displayMenu() {
     System.out.println("\n" + "=".repeat(50));
     System.out.println("            PERSONAL FINANCE TRACKER");
     System.out.println("=".repeat(50));
     System.out.println("1. Add Income Transaction");
     System.out.println("2. Add Expense Transaction");
     System.out.println("3. View All Transactions");
     System.out.println("4. View Monthly Summary");
     System.out.println("5. View Current Balance");
     System.out.println("6. View Categories");
     System.out.println("7. Save Data");
     System.out.println("8. Exit");
     System.out.println("=".repeat(50));
 }
 
 private static void addIncomeTransaction() {
     try {
         System.out.println("\n--- ADD INCOME TRANSACTION ---");
         
         System.out.print("Enter description: ");
         String description = scanner.nextLine();
         
         double amount = getDoubleInput("Enter amount: $");
         if (amount <= 0) {
             System.out.println("Amount must be positive.");
             return;
         }
         
         financeManager.displayCategories();
         System.out.print("Enter category name: ");
         String categoryName = scanner.nextLine();
         
         financeManager.addTransaction(description, amount, categoryName, 
                                     Transaction.TransactionType.INCOME);
     } catch (Exception e) {
         System.err.println("Error adding income transaction: " + e.getMessage());
     }
 }
 
 private static void addExpenseTransaction() {
     try {
         System.out.println("\n--- ADD EXPENSE TRANSACTION ---");
         
         System.out.print("Enter description: ");
         String description = scanner.nextLine();
         
         double amount = getDoubleInput("Enter amount: $");
         if (amount <= 0) {
             System.out.println("Amount must be positive.");
             return;
         }
         
         financeManager.displayCategories();
         System.out.print("Enter category name: ");
         String categoryName = scanner.nextLine();
         
         financeManager.addTransaction(description, amount, categoryName, 
                                     Transaction.TransactionType.EXPENSE);
     } catch (Exception e) {
         System.err.println("Error adding expense transaction: " + e.getMessage());
     }
 }
 
 private static void displayMonthlySummary() {
     try {
         System.out.println("\n--- MONTHLY SUMMARY ---");
         
         int currentYear = LocalDate.now().getYear();
         int currentMonth = LocalDate.now().getMonthValue();
         
         int year = getIntInput("Enter year (default " + currentYear + "): ");
         if (year == 0) year = currentYear;
         
         int month = getIntInput("Enter month (1-12, default " + currentMonth + "): ");
         if (month == 0) month = currentMonth;
         
         if (month < 1 || month > 12) {
             System.out.println("Invalid month. Please enter a value between 1 and 12.");
             return;
         }
         
         financeManager.displayMonthlySummary(year, month);
     } catch (Exception e) {
         System.err.println("Error displaying monthly summary: " + e.getMessage());
     }
 }
 
 private static int getIntInput(String prompt) {
     while (true) {
         try {
             System.out.print(prompt);
             String input = scanner.nextLine().trim();
             if (input.isEmpty()) return 0;
             return Integer.parseInt(input);
         } catch (NumberFormatException e) {
             System.out.println("Please enter a valid number.");
         }
     }
 }
 
 private static double getDoubleInput(String prompt) {
     while (true) {
         try {
             System.out.print(prompt);
             return Double.parseDouble(scanner.nextLine().trim());
         } catch (NumberFormatException e) {
             System.out.println("Please enter a valid amount.");
         }
     }
 }
}