package dealership.exceptions;

public class DuplicateEntityException extends RuntimeException {
    public DuplicateEntityException(String id) {
        super("Entity with id '" + id + "' already exists");
    }
}
