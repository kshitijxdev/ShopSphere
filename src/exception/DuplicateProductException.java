package exception;

public class DuplicateProductException extends RuntimeException{
    public DuplicateProductException(){
        super("Product ID Already Exists.");
    }
}
