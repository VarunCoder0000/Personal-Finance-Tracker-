package First_version;

//Category.java
import java.util.Objects;

public class Category {
 private String name;
 private String description;
 
 public Category(String name) {
     this.name = name;
     this.description = "";
 }
 
 public Category(String name, String description) {
     this.name = name;
     this.description = description;
 }
 
 // Getters and Setters
 public String getName() { return name; }
 public void setName(String name) { this.name = name; }
 public String getDescription() { return description; }
 public void setDescription(String description) { this.description = description; }
 
 @Override
 public boolean equals(Object obj) {
     if (this == obj) return true;
     if (obj == null || getClass() != obj.getClass()) return false;
     Category category = (Category) obj;
     return Objects.equals(name, category.name);
 }
 
 @Override
 public int hashCode() {
     return Objects.hash(name);
 }
 
 @Override
 public String toString() {
     return name + (description.isEmpty() ? "" : " (" + description + ")");
 }
 
 public String toFileString() {
     return name + "," + description;
 }
 
 public static Category fromFileString(String line) {
     String[] parts = line.split(",", 2);
     return new Category(parts[0], parts.length > 1 ? parts[1] : "");
 }
}