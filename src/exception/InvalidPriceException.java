package exception;

public class InvalidPriceException extends RuntimeException {
    public InvalidPriceException(){
        super("Price Must Be Greater Than 0.");
    }
}
