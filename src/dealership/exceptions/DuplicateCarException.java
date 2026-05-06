package dealership.exceptions;

public class DuplicateCarException  extends RuntimeException{
    public DuplicateCarException(String id){
        super("Car with id ' " + id + " ' already exists");
    }
}
