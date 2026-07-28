package interfaces;
import model.Product;
import java.util.List;

public interface ProductOperations {

    void addProduct(Product p);

    List<Product> getAllProducts();

    Product searchProduct(int id);

    void updateProduct(Product p);

    void removeProduct(int id);
}
