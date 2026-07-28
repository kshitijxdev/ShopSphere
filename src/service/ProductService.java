package service;
import exception.*;
import model.Product;
import interfaces.ProductOperations;
import java.io.*;
import java.util.List;
import repository.ProductDAO;

public class ProductService implements ProductOperations{

    private final ProductOperations dao = new ProductDAO();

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
            dao.addProduct(product);
    }

    @Override
    public Product searchProduct(int id){
        return dao.searchProduct(id);
    }

    @Override
    public List<Product> getAllProducts(){
        return dao.getAllProducts();
    }

    @Override
    public void removeProduct(int id){
        dao.removeProduct(id);
    }

    @Override
    public void updateProduct(Product product) {

        if (product.getPrice() <= 0)
            throw new InvalidPriceException();

        if (product.getQuantity() < 0)
            throw new InvalidQuantityException();

        if (product.getRating() < 0 || product.getRating() > 5)
            throw new InvalidRatingException();

        if (product.getDescription().trim().isEmpty())
            throw new InvalidDescriptionException();

        if (product.getName().trim().isEmpty())
            throw new InvalidProductNameException();

        if (product.getCategory().trim().isEmpty())
            throw new InvalidCategoryException();

        dao.updateProduct(product);
    }

}
