package dealership.service;

import dealership.domain.Car;
import dealership.domain.Customer;
import dealership.domain.Deal;
import dealership.domain.VehicleStatus;
import dealership.exceptions.InvalidCarStateException;
import dealership.repository.CarRepository;
import dealership.repository.CustomerRepository;
import dealership.repository.DealRepository;

public class SalesService {
    private final CarRepository carRepository;
    private final CustomerRepository customerRepository;
    private final DealRepository dealRepository;

    public SalesService(CarRepository carRepository, CustomerRepository customerRepository, DealRepository dealRepository) {
        this.carRepository = carRepository;
        this.customerRepository = customerRepository;
        this.dealRepository = dealRepository;
    }
    public Deal sellToCustomer(String carId, String customerId){
        if (carId == null || carId.isBlank()) throw new IllegalArgumentException("carId must not be blank");
        if (customerId == null || customerId.isBlank()) throw new IllegalArgumentException("customerId must not be blank");

        Car car = carRepository.findCarById(carId);
        Customer customer = customerRepository.findCustomerById(customerId);

        if(car.getStatus() != VehicleStatus.RESERVED){
            throw new InvalidCarStateException("Cannot sell car "+carId+ " (customer " +customerId+ ") status =" +car.getStatus() +
                    ". Must be RESERVED before selling."
            );
        }
        car.sell();
        Deal deal = new Deal(car.getId(),customer.getId());
        dealRepository.add(deal);
        return deal;
    }
}
