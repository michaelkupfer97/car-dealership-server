package dealership.exceptions;

public class InvalidCarStateException extends RuntimeException {
    public InvalidCarStateException(String message) {
        super(message);
    }
}
