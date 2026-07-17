package exception;

public class InvalidQuantityException extends RuntimeException{
    public InvalidQuantityException(){
        super("Quantity Must Be Greather Than Equal To 0.");
    }
}
