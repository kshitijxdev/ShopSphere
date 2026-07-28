package app;

import model.Product;
import service.ProductService;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void addProduct(Scanner sc, ProductService productService) {
        while (true) {
            try {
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

                Product product = new Product(name, price, Q, desc, cat, rate);
                productService.addProduct(product);
                System.out.println("""
            Product Added Successfully.
            Press 1 to Add More.
            Press 2 to Return to the main menu.
            """);
                int y = sc.nextInt();
                sc.nextLine();
                if(y==2){
                    return;
                }
            }
            catch(InputMismatchException e){
                System.out.println("Invalid Input Type. Try Again");
                sc.nextLine();
            }

            catch(RuntimeException e){
                System.out.println(e.getMessage());
                System.out.println("""
                Press 1 to Try Again.
                Press 2 to Return to the main menu.
                """);
                int x = sc.nextInt();
                if(x==2) {
                    return;
                }
            }

        }
    }
    public static void updateProduct(Scanner sc, ProductService productService) {
        while(true) {
            try{
            System.out.println("Enter the ID of the product");
            Product p = productService.searchProduct(sc.nextInt());
            sc.nextLine();
            if (p == null) {
                System.out.println("""
                        Wrong Product ID.
                        Press 1 to Try Again.
                        Press 2 to exit Update section.
                        """);
                int y = sc.nextInt();
                if (y == 2) {
                    System.out.println("Exited from Update section");
                    return;
                }
            } else {
                System.out.println("""
                        ====================================
                                UPDATE PRODUCT
                        ====================================
                        
                        1. Update Price.
                        2. Update Name.
                        3. Update Quantity.
                        4. Update Category.
                        5. Update Rating.
                        6. Update Description.
                        """);
                int choice = sc.nextInt();
                sc.nextLine();
                switch (choice) {
                    case 1:
                        System.out.println("Enter the new Price");
                        p.setPrice(sc.nextDouble());
                        productService.updateProduct(p);
                        sc.nextLine();
                        System.out.println("Price updated successfully");
                        break;
                    case 2:
                        System.out.println("Enter the new Name");
                        p.setName(sc.nextLine());
                        productService.updateProduct(p);
                        System.out.println("Name updated successfully");
                        break;
                    case 3:
                        System.out.println("Enter the new Quantity");
                        p.setQuantity(sc.nextInt());
                        productService.updateProduct(p);
                        sc.nextLine();
                        System.out.println("Quantity updated successfully");
                        break;
                    case 4:
                        System.out.println("Enter the new Category");
                        p.setCategory(sc.nextLine());
                        productService.updateProduct(p);
                        System.out.println("Category updated successfully");
                        break;
                    case 5:
                        System.out.println("Enter the Rating");
                        p.setRating(sc.nextDouble());
                        productService.updateProduct(p);
                        sc.nextLine();
                        System.out.println("Rating updated successfully");
                        break;
                    case 6:
                        System.out.println("Enter the Description");
                        p.setDescription(sc.nextLine());
                        productService.updateProduct(p);
                        System.out.println("Description Updated successfully");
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
                sc.nextLine();
                if (x == 2) {
                    return;
                }
            }
        }
            catch(InputMismatchException e){
                System.out.println(e.getMessage());
                sc.nextLine();
            }
            catch(RuntimeException e){
                System.out.println(e.getMessage());
            }
        }
    }
    public static void deleteProduct(Scanner sc, ProductService productService) {
        while (true) {
            try {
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
                    if (choice == 2) {
                        productService.removeProduct(p.getId());
                        System.out.println("Product deleted successfully.");
                    }
                    else if(choice==1){
                        System.out.println("Deletion cancelled");
                    }
                    else{
                        System.out.println("Invalis choice.");
                    }
                }
                System.out.println("""
                        Press:
                        1. Continue Deleting More.
                        2. Return To Main Menu.
                        """);
                int y = sc.nextInt();
                sc.nextLine();
                if (y == 2) {
                    return;
                }
            }
            catch(InputMismatchException e){
                System.out.println(e.getMessage());
                sc.nextLine();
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
            try {
                System.out.println("1. Add Product");
                System.out.println("2. View Products");
                System.out.println("3. Search ID");
                System.out.println("4. Update Records");
                System.out.println("5. Delete Product");
                System.out.println("6. Stop Application");
                int choice = sc.nextInt();
                sc.nextLine();
                switch (choice) {
                    case 1:
                        addProduct(sc, productService);
                        break;
                    case 2:
                        List<Product> l = productService.getAllProducts();
                        if(l.isEmpty()){
                            System.out.println("No products available");
                        }
                        else{
                        for(Product p : l ) {
                            System.out.println(p);
                        }
                        }
                        break;
                    case 3:
                        System.out.println("Please enter the product id to search");
                        int id = sc.nextInt();
                        sc.nextLine();
                        Product p = productService.searchProduct(id);
                        if (p == null) {
                            System.out.println("Product ID doesnt exists");
                        } else {
                            System.out.println(p);
                        }
                        break;
                    case 4:
                        updateProduct(sc, productService);
                        break;
                    case 5:
                        deleteProduct(sc, productService);
                        break;
                    case 6:
                        sc.close();
                        System.out.println("Application Stopped");
                        return;
                    default:
                        System.out.println("Invalid choice. Please try again");
                }
            }
            catch(InputMismatchException e){
                System.out.println(e.getMessage());
                sc.nextLine();
            }
        }
    }
}