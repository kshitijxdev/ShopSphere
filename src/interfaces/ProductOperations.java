package interfaces;
import model.Product;

public interface ProductOperations {

    void addProduct(Product product);

    Product searchProduct(int id);

    void removeProduct(Product p);

    void showProducts();
}
