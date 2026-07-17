package exception;

public class InvalidCategoryException extends RuntimeException{
    public InvalidCategoryException(){
        super("Invalid Category Name.");
    }
}
