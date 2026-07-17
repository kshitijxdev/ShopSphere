package exception;

public class InvalidDescriptionException extends RuntimeException{
    public InvalidDescriptionException(){
        super("Invalid Product Description");
    }
}
