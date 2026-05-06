package dealership.exceptions;

public class DealNotFoundException extends RuntimeException{
    public DealNotFoundException(String id){
        super("Deal with id ' " + id + "' not found.");
    }

}
