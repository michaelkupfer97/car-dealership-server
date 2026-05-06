package dealership;

import dealership.domain.Car;
import dealership.domain.Customer;
import dealership.domain.Deal;
import dealership.repository.CarRepository;
import dealership.repository.CustomerRepository;
import dealership.repository.DealRepository;
import dealership.service.InventoryService;
import dealership.service.SalesService;

public class Main {
    public static void main(String[] args) {
        CarRepository carRepository = new CarRepository();
        CustomerRepository customerRepository = new CustomerRepository();
        DealRepository dealRepository = new DealRepository();

        InventoryService inventoryService = new InventoryService(carRepository);
        SalesService salesService = new SalesService(carRepository, customerRepository, dealRepository);

        carRepository.add(new Car("CAR-1", "Ford", "Mustang", 2025));
        customerRepository.add(new Customer("CUST-1", "Dana", "050-1234567"));

        System.out.println("=== Reserve CAR-1 ===");
        inventoryService.reserve("CAR-1");

        System.out.println("=== Sell CAR-1 to CUST-1 ===");
        Deal deal = salesService.sellToCustomer("CAR-1", "CUST-1");
        System.out.println(deal);

        System.out.println("=== Deals ===");
        dealRepository.findAllDeals().forEach(System.out::println);

        System.out.println("=== Try reserve SOLD (should fail) ===");
        inventoryService.reserve("CAR-1");
    }
}
