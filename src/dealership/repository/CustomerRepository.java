package dealership.repository;

import dealership.domain.Customer;
import dealership.exceptions.CustomerNotFoundException;
import dealership.exceptions.DuplicateCustomerException;

import java.util.List;

public class CustomerRepository {
    private final InMemoryRepository<Customer, String> repo =
            new InMemoryRepository<>(Customer::getId, CustomerNotFoundException::new, DuplicateCustomerException::new);

    public void add(Customer customer) {
        repo.add(customer);
    }

    public List<Customer> findAllCustomers() {
        return repo.findAll();
    }

    public Customer findCustomerById(String id) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("id must not be blank");
        return repo.findById(id);
    }

    public void removeCustomerById(String id) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("id must not be blank");
        repo.removeById(id);
    }
}
