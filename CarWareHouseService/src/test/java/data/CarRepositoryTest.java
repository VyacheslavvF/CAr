package data;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.Optional;

class CarRepositoryTest {

    private CarRepository repository;

    @BeforeEach
    void setUp() {
        repository = new CarRepository();
    }

    @Test
    void testAddCar() {
        Car car = new Car("VIN123", "Toyota", "Camry", 2022, 25000.0);
        repository.addCar(car);

        assertEquals(1, repository.getTotalCarsCount());
    }

    @Test
    void testAddDuplicateCar() {
        Car car1 = new Car("VIN123", "Toyota", "Camry", 2022, 25000.0);
        Car car2 = new Car("VIN123", "Honda", "Accord", 2021, 22000.0);

        repository.addCar(car1);
        assertThrows(IllegalArgumentException.class, () -> repository.addCar(car2));
    }

    @Test
    void testFindCarByVin() {
        Car car = new Car("VIN123", "Toyota", "Camry", 2022, 25000.0);
        repository.addCar(car);

        Optional<Car> found = repository.findCarByVin("VIN123");
        assertTrue(found.isPresent());
        assertEquals("Toyota", found.get().getBrand());
    }

    @Test
    void testFindCarsByBrand() {
        Car car1 = new Car("VIN001", "Toyota", "Camry", 2022, 25000.0);
        Car car2 = new Car("VIN002", "Toyota", "Corolla", 2020, 18000.0);
        Car car3 = new Car("VIN003", "Honda", "Accord", 2021, 22000.0);

        repository.addCar(car1);
        repository.addCar(car2);
        repository.addCar(car3);

        List<Car> toyotas = repository.findCarsByBrand("Toyota");
        assertEquals(2, toyotas.size());
    }

    @Test
    void testSellCar() {
        Car car = new Car("VIN123", "Toyota", "Camry", 2022, 25000.0);
        repository.addCar(car);

        assertTrue(repository.sellCar("VIN123"));
        assertFalse(car.isInStock());
    }

    @Test
    void testUpdateCarPrice() {
        Car car = new Car("VIN123", "Toyota", "Camry", 2022, 25000.0);
        repository.addCar(car);

        assertTrue(repository.updateCarPrice("VIN123", 26000.0));
        assertEquals(26000.0, car.getPrice());
    }

    @Test
    void testGetCarsInStock() {
        Car car1 = new Car("VIN001", "Toyota", "Camry", 2022, 25000.0);
        Car car2 = new Car("VIN002", "Honda", "Accord", 2021, 22000.0);
        car2.setInStock(false);

        repository.addCar(car1);
        repository.addCar(car2);

        List<Car> inStock = repository.getCarsInStock();
        assertEquals(1, inStock.size());
        assertEquals("VIN001", inStock.get(0).getVin());
    }
}
