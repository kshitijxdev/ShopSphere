import model.Product;
import service.ProductService;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void addProduct(Scanner sc, ProductService productService) {
        while (true) {
            try {
                System.out.println("enter the product ID: ");
                int id = sc.nextInt();
                sc.nextLine();
                System.out.println("enter the product name: ");
                String name = sc.nextLine();
                System.out.println("enter the product price: ");
                double price = sc.nextDouble();
                sc.nextLine();
                System.out.println("enter the product Quantity: ");
                int Q = sc.nextInt();
                sc.nextLine();
                System.out.println("enter the product description: ");
                String desc = sc.nextLine();
                System.out.println("enter the product category: ");
                String cat = sc.nextLine();
                System.out.println("enter the product rating: ");
                double rate = sc.nextDouble();
                sc.nextLine();

                Product product = new Product(id, name, price, Q, desc, cat, rate);
                productService.addProduct(product);
                System.out.println("Product Added Successfully.");
            }
            catch(InputMismatchException e){
                System.out.println("Invalid Input Type. Try Again");
                sc.nextLine();
                continue;
            }

            catch(RuntimeException e){
                System.out.println(e.getMessage());
            }
                System.out.println("""
            Press 1 to try again.
            Press 2 to Return to the main menu.
            """);
            int y = sc.nextInt();
            sc.nextLine();
            if(y==2){
                return;
            }
        }
    }
    public static void loadSampleProducts(ProductService productService) {

        productService.addProduct(new Product(
                101,
                "Dell Inspiron 15",
                59999.99,
                10,
                "16GB RAM, 512GB SSD",
                "Electronics",
                4.6));

        productService.addProduct(new Product(
                102,
                "iPhone 16",
                79999.99,
                20,
                "128GB Storage",
                "Electronics",
                4.8));

        productService.addProduct(new Product(
                103,
                "Logitech MX Master 3S",
                8999.50,
                35,
                "Wireless Productivity Mouse",
                "Accessories",
                4.9));

        productService.addProduct(new Product(
                104,
                "Samsung Galaxy Watch 7",
                24999.00,
                15,
                "AMOLED Smart Watch",
                "Wearables",
                4.7));

        productService.addProduct(new Product(
                105,
                "Sony WH-1000XM5",
                29999.99,
                12,
                "Noise Cancelling Headphones",
                "Audio",
                4.9));

        productService.addProduct(new Product(
                106,
                "HP Victus 15",
                68999.00,
                8,
                "Ryzen 7 Gaming Laptop",
                "Electronics",
                4.5));

        productService.addProduct(new Product(
                107,
                "Keychron K8",
                5499.00,
                25,
                "RGB Mechanical Keyboard",
                "Accessories",
                4.4));

        productService.addProduct(new Product(
                108,
                "Redmi Buds 6 Pro",
                3999.00,
                50,
                "True Wireless Earbuds",
                "Audio",
                4.3));

        System.out.println("Sample products loaded successfully.");
    }
    public static void updateProduct(Scanner sc, ProductService productService) {
        while(true) {
            System.out.println("Enter the ID of the product");
            Product p = productService.searchProduct(sc.nextInt());
            sc.nextLine();
            if (p == null) {
                System.out.println("""
                        Wrong Product ID.
                        Press 1 to Try Again.
                        Press 2 to exit Update section.
                        """);
                int y= sc.nextInt();
                if(y==2){
                    System.out.println("Exited from Update section");
                    return;
                }
            }
            else{
                System.out.println("""
                        ====================================
                                UPDATE PRODUCT
                        ====================================
                        
                        1. Update Price.
                        2. Update Name.
                        3. Update Quantity.
                        4. Update Category.
                        5. Update Rating.
                        """);
                int choice = sc.nextInt();
                sc.nextLine();
                switch (choice) {
                    case 1:
                        System.out.println("Enter the new Price");
                        productService.updatePrice(sc.nextDouble(),p);
                        sc.nextLine();
                        System.out.println("Price updated successfully");
                        break;
                    case 2:
                        System.out.println("Enter the new Name");
                        productService.updateName(sc.nextLine(),p);
                        System.out.println("Name updated successfully");
                        break;
                    case 3:
                        System.out.println("Enter the new Quantity");
                        productService.updateQuantity(sc.nextInt(),p);
                        sc.nextLine();
                        System.out.println("Quantity updated successfully");
                        break;
                    case 4:
                        System.out.println("Enter the new Category");
                        productService.updateCategory(sc.nextLine(),p);
                        System.out.println("Category updated successfully");
                        break;
                    case 5:
                        System.out.println("Enter the Rating");
                        productService.updateRating(sc.nextDouble(),p);
                        sc.nextLine();
                        System.out.println("Rating updated successfully");
                        break;
                    default:
                        System.out.println("Invalid update option.");

                }
                System.out.println("""
                        Do you want to Update more products?
                        Press:
                        1. Yes.
                        2. No.
                        """);
                int x = sc.nextInt();
                if(x==2){
                    return;
                }
            }
        }
    }
    public static void deleteProduct(Scanner sc, ProductService productService) {
        while (true) {
            System.out.println("Enter the Product ID which you want to delete: ");
            int x = sc.nextInt();
            sc.nextLine();
            Product p = productService.searchProduct(x);
            if (p == null) {
                System.out.println("Product ID not found");
            } else {
                System.out.println(p);
                System.out.println("""
Are you sure you want to delete this product?

1. No
2. Yes
""");
                int choice = sc.nextInt();
                sc.nextLine();
                if(choice==2) {
                    productService.removeProduct(p);
                    System.out.println("Product deleted successfully.");
                }
            }
            System.out.println("""
                    Press:
                    1. Continue Deleting More.
                    2. Return To Main Menu.
                    """);
            int y = sc.nextInt();
            sc.nextLine();
            if(y==2){
                return;
            }
        }
    }
    public static void main(String[] args) {
        System.out.println("""
====================================
      Welcome to ShopSphere
====================================
""");


        Scanner sc = new Scanner(System.in);
        ProductService productService = new ProductService();
        while(true) {
            System.out.println("1. Add Product");
            System.out.println("2. View Products");
            System.out.println("3. Search ID");
            System.out.println("4. Load sample products");
            System.out.println("5. Update Records");
            System.out.println("6. Delete Product");
            System.out.println("7. Stop Application");
            int choice = sc.nextInt();
            sc.nextLine();
            switch (choice){
                case 1:
                    addProduct(sc, productService);
                    break;
                case 2:
                    productService.showProducts();
                    break;
                case 3:
                    System.out.println("Please enter the product id to search");
                    int id = sc.nextInt();
                    sc.nextLine();
                    Product p = productService.searchProduct(id);
                    if(p==null){
                        System.out.println("Product ID doesnt exists");
                    }
                    else{
                        System.out.println(p);
                    }
                    break;
                case 4:
                    loadSampleProducts(productService);
                    break;
                case 5:
                    updateProduct(sc,productService);
                    break;
                case 6:
                    deleteProduct(sc,productService);
                    break;
                case 7:
                    System.out.println("Application Stopped");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again");
            }

        }

    }
}