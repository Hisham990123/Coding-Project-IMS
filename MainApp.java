import java.util.Scanner;
import java.util.InputMismatchException;

public class MainApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        InventoryManager manager = new InventoryManager();

        manager.addProduct(new Product(101, "Laptop", 2000, 6));
        manager.addProduct(new Product(102, "iPhone", 500, 20));
        manager.addProduct(new PerishableProduct(201, "Milk", 1.50, 67, "05-12-2025"));
        manager.addProduct(new PerishableProduct(202, "Orange Juice", 2.00, 99, "02-12-2025"));
        
        while (true) {
            System.out.println("====== Inventory Management System ======");
            System.out.println("1. Add Product");
            System.out.println("2. View All Products");
            System.out.println("3. Update Product");
            System.out.println("4. Delete Product");
            System.out.println("5. Search Product by ID");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
        
            try {
                int choice = scanner.nextInt();

                int productId = 0;

                switch(choice) {
                    case 1:
                        System.out.print("ID: ");
                        productId = scanner.nextInt();
                        scanner.nextLine();

                        System.out.print("Name: ");
                        String name = scanner.nextLine();

                        System.out.print("Price: ");
                        double price = scanner.nextDouble();

                        System.out.print("Quantity: ");
                        int quantity = scanner.nextInt();

                        Product p = new Product(productId, name, price, quantity);
                        manager.addProduct(p);
                        break;

                    case 2:
                        manager.viewProducts();
                        break;

                    case 3:
                        System.out.print("Enter ID to update: ");
                        productId = scanner.nextInt();
                        System.out.print("New Price: ");
                        double p2 = scanner.nextDouble();
                        System.out.print("New Quantity: ");
                        int q2 = scanner.nextInt();

                        manager.updateProduct(productId, p2, q2);
                        break;

                    case 4:
                        System.out.print("Enter ID to delete: ");
                        productId = scanner.nextInt();
                        manager.deleteProduct(productId);
                        break;

                    case 5:
                        System.out.print("Enter ID to search: ");
                        productId = scanner.nextInt();
                        Product found = manager.searchProduct(productId);
                        found.displayProductInfo();
                        break;
                    
                    case 6:
                        System.out.println("Closing IMS.");
                        System.exit(0);
                        break;

                    default:
                        System.out.println("Invalid Number, please try again.");
                }

            } catch (InputMismatchException e) {
                System.out.println("Error: Not a number.");
                scanner.nextLine();
            } catch (ProductNotFoundException e) {
                System.out.println(e.getMessage());
            } 
      
        }
    
    }
}