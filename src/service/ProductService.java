package service;
import exception.*;
import model.Product;
import interfaces.ProductOperations;
import java.io.*;
import java.util.HashMap;

public class ProductService implements ProductOperations{
    private HashMap<Integer,Product> products = new HashMap<>();

    @Override
    public void addProduct(Product product){
            if (product.getPrice() <= 0) {
                throw new InvalidPriceException();
            }

            if(product.getQuantity()<0){
                throw new InvalidQuantityException();
            }

            if(product.getRating()<0 || product.getRating()>5){
                throw new InvalidRatingException();
            }
            if(product.getDescription().trim().isEmpty()){
                throw new InvalidDescriptionException();
            }
        if(product.getName().trim().isEmpty()){
            throw new InvalidProductNameException();
        }
        if(product.getCategory().trim().isEmpty()){
            throw new InvalidCategoryException();
        }

            if (products.containsKey(product.getId())) {
                throw new DuplicateProductException();
            }
            products.put(product.getId(),product);
            saveProducts();
    }

    @Override
    public void showProducts(){
        if(products.isEmpty()) {
            System.out.println("No Products Available");
            return;
        }

        for(Product p : products.values()){
            System.out.println(p);
        }
    }

    @Override
    public Product searchProduct(int id){
        return products.get(id);
    }

    @Override
    public void removeProduct(Product p){
        products.remove(p.getId());
        saveProducts();
    }

    public void saveProducts() {

        try {
            File file = new File("products.txt");
            file.createNewFile();

            FileWriter writer = new FileWriter(file);
            for(Product p:products.values()) {
                writer.write(
                        p.getId()+","+
                                p.getName()+","+
                                p.getPrice()+","+
                                p.getQuantity()+","+
                                p.getDescription()+","+
                                p.getCategory()+","+
                                p.getRating()
                );
                writer.write("\n");
            }

            writer.close();

        }

        catch(IOException e){
            System.out.println(e.getMessage());
        }
    }

    public void loadProducts(){
        try {
            FileReader reader = new FileReader("products.txt");
            BufferedReader br = new BufferedReader(reader);

            String line;
            while ((line=br.readLine())!=null) {
                String[] parts = line.split(",");
                int id = Integer.parseInt(parts[0]);
                String name = parts[1];
                double price = Double.parseDouble(parts[2]);
                int quantity = Integer.parseInt(parts[3]);
                String description = parts[4];
                String category = parts[5];
                double rating = Double.parseDouble(parts[6]);

                 products.put(id,
                         new Product(id,
                         name,
                         price,
                         quantity,
                         description,
                         category,
                         rating));
            }
            br.close();
        }
        catch(IOException e){
            System.out.println(e.getMessage());
        }
    }
    public void updatePrice(double price, Product p){
        if (price <= 0) {
            throw new InvalidPriceException();
        }
        p.setPrice(price);
        saveProducts();
    }
    public void updateName(String name, Product p){
        if(name.trim().isEmpty()){
            throw new InvalidProductNameException();
        }
        p.setName(name);
        saveProducts();
    }
    public void updateQuantity(int quantity, Product p){
        if(quantity<0){
            throw new InvalidQuantityException();
        }

        p.setQuantity(quantity);
        saveProducts();
    }
    public void updateCategory(String category, Product p){
        if(category.trim().isEmpty()){
            throw new InvalidCategoryException();
        }
        p.setCategory(category);
        saveProducts();
    }
    public void updateRating(double rating, Product p){
        if(rating<0 || rating>5){
            throw new InvalidRatingException();
        }
        p.setRating(rating);
        saveProducts();
    }
    public void updateDescription(String desc, Product p){
        if(desc.trim().isEmpty()){
            throw new InvalidDescriptionException();
        }
        p.setDescription(desc);
        saveProducts();
    }
}
