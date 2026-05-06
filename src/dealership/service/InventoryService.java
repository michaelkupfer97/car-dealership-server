package dealership.service;

import dealership.domain.Car;
import dealership.repository.CarRepository;

public class InventoryService {
    private final CarRepository repo;

    public InventoryService(CarRepository repo) {
        this.repo = repo;
    }

    public void reserve(String id) {
        Car car = repo.findCarById(id);
        car.reserve();
    }

    public void sell(String id) {
        Car car = repo.findCarById(id);
        car.sell();
    }

}
