package service;
import model.Product;
import java.util.ArrayList;

public class ProductService {
    private ArrayList<Product> products = new ArrayList<>();
    public boolean addProduct(Product product){
        Product p = searchProduct(product.getId());
        if (p == null) {
            products.add(product);
            return true;
        }
        else{
            return false;
        }
    }
    public void showProducts(){
        for(Product p : products){
            System.out.println(p);
        }
    }
    public Product searchProduct(int id){
        for(Product p : products){
            if(id==p.getId()){
                return p;
            }
        }
        return null;
    }
    public void removeProduct(Product p){
        products.remove(p);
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
