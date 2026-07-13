package service;
import model.Product;
import java.util.ArrayList;

public class ProductService {
    private ArrayList<Product> products = new ArrayList<>();
    public void addProduct(Product product){
        products.add(product);
    }
    public void showProduct(){
        for(Product p : products){
            System.out.println(p);
        }
    }
    public Product searchProducts(int id){
        for(Product p : products){
            if(id==p.getId()){
                return p;
            }
        }
        return null;
    }
    public void updatePrice(double price, Product p){
        p.setPrice(price);
    }
    public void updateName(String name, Product p){
        p.setName(name);
    }
    public void updateQuantity(int quantity, Product p){
        p.setQuantity(quantity);
    }
    public void updateCategory(String category, Product p){
        p.setCategory(category);
    }
    public void updateRating(double rating, Product p){
        p.setRating(rating);
    }
}
