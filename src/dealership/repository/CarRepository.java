package dealership.repository;

import dealership.domain.Car;
import dealership.exceptions.CarNotFoundException;
import dealership.exceptions.DuplicateCarException;

import java.util.List;

public class CarRepository {
    private final InMemoryRepository<Car, String> repo =
            new InMemoryRepository<>(Car::getId, CarNotFoundException::new, DuplicateCarException::new);

    public void add(Car car) {
        repo.add(car);
    }

    public Car findCarById(String id) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("id must not be blank");
        return repo.findById(id);
    }

    public List<Car> findAllCars() {
        return repo.findAll();
    }

    public void removeCarById(String id) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("id must not be blank");
        repo.removeById(id);
    }
}




