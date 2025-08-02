package First_version;

//FileManager.java
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileManager {
 private static final String TRANSACTIONS_FILE = "transactions.txt";
 private static final String CATEGORIES_FILE = "categories.txt";
 
 public void saveTransactions(List<Transaction> transactions) {
     try (PrintWriter writer = new PrintWriter(new FileWriter(TRANSACTIONS_FILE))) {
         for (Transaction transaction : transactions) {
             writer.println(transaction.toFileString());
         }
     } catch (IOException e) {
         System.err.println("Error saving transactions: " + e.getMessage());
     }
 }
 
 public ArrayList<Transaction> loadTransactions(List<Category> categories) {
     ArrayList<Transaction> transactions = new ArrayList<>();
     File file = new File(TRANSACTIONS_FILE);
     
     if (!file.exists()) {
         return transactions;
     }
     
     try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
         String line;
         while ((line = reader.readLine()) != null) {
             Transaction transaction = Transaction.fromFileString(line, categories);
             if (transaction != null) {
                 transactions.add(transaction);
             }
         }
     } catch (IOException e) {
         System.err.println("Error loading transactions: " + e.getMessage());
     }
     
     return transactions;
 }
 
 public void saveCategories(List<Category> categories) {
     try (PrintWriter writer = new PrintWriter(new FileWriter(CATEGORIES_FILE))) {
         for (Category category : categories) {
             writer.println(category.toFileString());
         }
     } catch (IOException e) {
         System.err.println("Error saving categories: " + e.getMessage());
     }
 }
 
 public ArrayList<Category> loadCategories() {
     ArrayList<Category> categories = new ArrayList<>();
     File file = new File(CATEGORIES_FILE);
     
     if (!file.exists()) {
         return categories;
     }
     
     try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
         String line;
         while ((line = reader.readLine()) != null) {
             Category category = Category.fromFileString(line);
             if (category != null) {
                 categories.add(category);
             }
         }
     } catch (IOException e) {
         System.err.println("Error loading categories: " + e.getMessage());
     }
     
     return categories;
 }
}