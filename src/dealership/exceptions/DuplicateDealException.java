package dealership.exceptions;

public class DuplicateDealException extends RuntimeException{
    public DuplicateDealException(String id) {
        super("Deal with id '" + id + "' already exists.");
    }
}
