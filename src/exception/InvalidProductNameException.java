package exception;

public class InvalidProductNameException extends RuntimeException{
    public InvalidProductNameException(){
        super("Invalid Product Name.");
    }
}
