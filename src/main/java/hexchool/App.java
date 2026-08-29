package hexchool;

import hexchool.config.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;
import hexchool.services.CategoryService;
import hexchool.repositories.CategoryRepository;
import hexchool.models.Category;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        DatabaseConnection dbConnection = new DatabaseConnection();
        Connection conn = dbConnection.getConnection();
        CategoryService categoryService = new CategoryService(new CategoryRepository(conn));

        Scanner scanner = new Scanner(System.in);

        // Menu : 
        // 1. Add Category
        // 2. List Category

        // 3. Add Product
        // 4. List Product

        // 5. Add Transaction
        // 6. List Transaction

        // 7. Exit

        int choice = 0;

        while (choice != 7) {
            // Display menu options
            System.out.println("Menu :");
            System.out.println("1. Add Category");
            System.out.println("2. List Category");
            System.out.println("3. Add Product");
            System.out.println("4. List Product");
            System.out.println("5. Add Transaction");
            System.out.println("6. List Transaction");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");
            
            // Read user input
            choice = scanner.nextInt();

            switch(choice){
                case 1 : 
                    // Add Category
                    System.out.print("Enter category name: ");
                    String categoryName = scanner.next();

                    System.out.print("Enter category code: ");
                    String categoryCode = scanner.next();

                    Category category = new Category(0, categoryName, categoryCode);

                    try {
                        categoryService.addCategory(category);
                        System.out.println("Category added successfully.");
                    } catch (Exception e) {
                        System.out.println("Error adding category: " + e.getMessage());
                    }
                    break;
                case 2 :
                    // List Category
                    try {
                        ResultSet rs = categoryService.getAllCategories();
                        while (rs.next()) {
                            System.out.println("ID: " + rs.getInt("id") + ", Name: " + rs.getString("name") + ", Code: " + rs.getString("code"));
                        }

                        // Pause
                        System.out.println("Press Enter to continue...");
                        scanner.nextLine(); // Consume the newline character

                    } catch (Exception e) {
                        System.out.println("Error listing categories: " + e.getMessage());
                    }
                    break;
            }
        }
    }
}
