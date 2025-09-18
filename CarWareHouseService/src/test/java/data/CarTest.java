package data;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CarTest {

    @Test
    void testCarCreation() {
        Car car = new Car("VIN123", "Toyota", "Camry", 2022, 25000.0);

        assertEquals("VIN123", car.getVin());
        assertEquals("Toyota", car.getBrand());
        assertEquals("Camry", car.getModel());
        assertEquals(2022, car.getYear());
        assertEquals(25000.0, car.getPrice());
        assertTrue(car.isInStock());
    }

    @Test
    void testSetInStock() {
        Car car = new Car("VIN123", "Toyota", "Camry", 2022, 25000.0);
        car.setInStock(false);

        assertFalse(car.isInStock());
    }

    @Test
    void testSetPrice() {
        Car car = new Car("VIN123", "Toyota", "Camry", 2022, 25000.0);
        car.setPrice(26000.0);

        assertEquals(26000.0, car.getPrice());
    }

    @Test
    void testEqualsAndHashCode() {
        Car car1 = new Car("VIN123", "Toyota", "Camry", 2022, 25000.0);
        Car car2 = new Car("VIN123", "Honda", "Accord", 2021, 22000.0);
        Car car3 = new Car("VIN456", "Toyota", "Camry", 2022, 25000.0);

        assertEquals(car1, car2);
        assertNotEquals(car1, car3);
        assertEquals(car1.hashCode(), car2.hashCode());
        assertNotEquals(car1.hashCode(), car3.hashCode());
    }
}
