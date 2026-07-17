package service;
import exception.*;
import model.Product;

import java.util.ArrayList;

public class ProductService {
    private ArrayList<Product> products = new ArrayList<>();
    public void addProduct(Product product) {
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

            if (searchProduct(product.getId())!=null) {
                throw new DuplicateProductException();
            }
            products.add(product);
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
