package dealership.exceptions;

public class DuplicateCustomerException extends RuntimeException{
    public DuplicateCustomerException(String id){
        super("Customer with id ' " + id + " ' already exists");
    }
}
