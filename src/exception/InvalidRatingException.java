package exception;

public class InvalidRatingException extends RuntimeException{
    public InvalidRatingException(){
        super("Rating Must Be Between 0 to 5");
    }
}
