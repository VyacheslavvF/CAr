package business_logic;

import data.Car;
import data.CarRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

class CarServiceTest {

    private CarRepository repository;
    private CarService carService;

    @BeforeEach
    void setUp() {
        repository = new CarRepository();
        carService = new CarService(repository);
    }

    @Test
    void testAddNewCarValidParameters() {
        // Добавляем автомобиль с корректными параметрами
        carService.addNewCar("VIN123", "Toyota", "Camry", 2022, 25000.0);

        // Проверяем, что автомобиль добавлен в репозиторий
        Car car = repository.findCarByVin("VIN123").orElse(null);
        assertNotNull(car);
        assertEquals("Toyota", car.getBrand());
        assertEquals("Camry", car.getModel());
        assertEquals(2022, car.getYear());
        assertEquals(25000.0, car.getPrice());
        assertTrue(car.isInStock());
    }

    @Test
    void testAddNewCarInvalidVin() {
        // Пытаемся добавить автомобиль с пустым VIN
        Exception exception = assertThrows(IllegalArgumentException.class, () ->
                carService.addNewCar("", "Toyota", "Camry", 2022, 25000.0));

        assertEquals("VIN не может быть пустым", exception.getMessage());
    }

    @Test
    void testAddNewCarInvalidBrand() {
        // Пытаемся добавить автомобиль с пустой маркой
        Exception exception = assertThrows(IllegalArgumentException.class, () ->
                carService.addNewCar("VIN123", "", "Camry", 2022, 25000.0));

        assertEquals("Марка не может быть пустой", exception.getMessage());
    }

    @Test
    void testAddNewCarInvalidModel() {
        // Пытаемся добавить автомобиль с пустой моделью
        Exception exception = assertThrows(IllegalArgumentException.class, () ->
                carService.addNewCar("VIN123", "Toyota", "", 2022, 25000.0));

        assertEquals("Модель не может быть пустой", exception.getMessage());
    }

    @Test
    void testAddNewCarInvalidYear() {
        // Пытаемся добавить автомобиль с некорректным годом
        Exception exception = assertThrows(IllegalArgumentException.class, () ->
                carService.addNewCar("VIN123", "Toyota", "Camry", 1899, 25000.0));

        assertEquals("Некорректный год выпуска", exception.getMessage());
    }

    @Test
    void testAddNewCarInvalidPrice() {
        // Пытаемся добавить автомобиль с отрицательной ценой
        Exception exception = assertThrows(IllegalArgumentException.class, () ->
                carService.addNewCar("VIN123", "Toyota", "Camry", 2022, -1000.0));

        assertEquals("Цена должна быть положительной", exception.getMessage());
    }

    @Test
    void testSellCarSuccess() {
        // Добавляем автомобиль
        carService.addNewCar("VIN123", "Toyota", "Camry", 2022, 25000.0);

        // Продаем автомобиль
        boolean result = carService.sellCar("VIN123");

        // Проверяем, что операция успешна и автомобиль продан
        assertTrue(result);
        Car car = repository.findCarByVin("VIN123").orElse(null);
        assertNotNull(car);
        assertFalse(car.isInStock());
    }

    @Test
    void testSellCarNotFound() {
        // Пытаемся продать несуществующий автомобиль
        boolean result = carService.sellCar("NONEXISTENT");

        // Проверяем, что операция не удалась
        assertFalse(result);
    }

    @Test
    void testUpdateCarPriceSuccess() {
        // Добавляем автомобиль
        carService.addNewCar("VIN123", "Toyota", "Camry", 2022, 25000.0);

        // Обновляем цену
        boolean result = carService.updateCarPrice("VIN123", 26000.0);

        // Проверяем, что операция успешна и цена обновлена
        assertTrue(result);
        Car car = repository.findCarByVin("VIN123").orElse(null);
        assertNotNull(car);
        assertEquals(26000.0, car.getPrice());
    }

    @Test
    void testUpdateCarPriceInvalidPrice() {
        // Добавляем автомобиль
        carService.addNewCar("VIN123", "Toyota", "Camry", 2022, 25000.0);

        // Пытаемся установить отрицательную цену
        Exception exception = assertThrows(IllegalArgumentException.class, () ->
                carService.updateCarPrice("VIN123", -1000.0));

        assertEquals("Цена должна быть положительной", exception.getMessage());
    }

    @Test
    void testUpdateCarPriceNotFound() {
        // Пытаемся обновить цену несуществующего автомобиля
        boolean result = carService.updateCarPrice("NONEXISTENT", 26000.0);

        // Проверяем, что операция не удалась
        assertFalse(result);
    }

    @Test
    void testSearchCarsByBrand() {
        // Добавляем несколько автомобилей
        carService.addNewCar("VIN001", "Toyota", "Camry", 2022, 25000.0);
        carService.addNewCar("VIN002", "Toyota", "Corolla", 2020, 18000.0);
        carService.addNewCar("VIN003", "Honda", "Accord", 2021, 22000.0);

        // Ищем автомобили Toyota
        List<Car> result = carService.searchCarsByBrand("Toyota");

        // Проверяем, что найдено 2 автомобиля Toyota
        assertEquals(2, result.size());
        assertTrue(result.stream().allMatch(car -> car.getBrand().equals("Toyota")));
    }

    @Test
    void testSearchCarsByBrandEmptyBrand() {
        // Пытаемся искать с пустой маркой
        Exception exception = assertThrows(IllegalArgumentException.class, () ->
                carService.searchCarsByBrand(""));

        assertEquals("Марка для поиска не может быть пустой", exception.getMessage());
    }

    @Test
    void testCalculateTotalInventoryValue() {
        // Добавляем несколько автомобилей
        carService.addNewCar("VIN001", "Toyota", "Camry", 2022, 25000.0);
        carService.addNewCar("VIN002", "Honda", "Accord", 2021, 22000.0);

        // Вычисляем общую стоимость
        double totalValue = carService.calculateTotalInventoryValue();

        // Проверяем, что общая стоимость корректна
        assertEquals(47000.0, totalValue);
    }

    @Test
    void testGetCarInfoFound() {
        // Добавляем автомобиль
        carService.addNewCar("VIN123", "Toyota", "Camry", 2022, 25000.0);

        // Получаем информацию об автомобиле
        Car car = carService.getCarInfo("VIN123");

        // Проверяем, что информация корректна
        assertEquals("Toyota", car.getBrand());
        assertEquals("Camry", car.getModel());
        assertEquals(2022, car.getYear());
        assertEquals(25000.0, car.getPrice());
    }

    @Test
    void testGetCarInfoNotFound() {
        // Пытаемся получить информацию о несуществующем автомобиле
        Exception exception = assertThrows(IllegalArgumentException.class, () ->
                carService.getCarInfo("NONEXISTENT"));

        assertEquals("Автомобиль с VIN NONEXISTENT не найден", exception.getMessage());
    }

    @Test
    void testPrintInventoryReportDoesNotThrow() {
        // Добавляем автомобили
        carService.addNewCar("VIN001", "Toyota", "Camry", 2022, 25000.0);
        carService.addNewCar("VIN002", "Honda", "Accord", 2021, 22000.0);

        // Проверяем, что метод не выбрасывает исключений
        assertDoesNotThrow(() -> carService.printInventoryReport());
    }

    @Test
    void testPrintAllCarsDoesNotThrow() {
        // Добавляем автомобиль
        carService.addNewCar("VIN001", "Toyota", "Camry", 2022, 25000.0);

        // Проверяем, что метод не выбрасывает исключений
        assertDoesNotThrow(() -> carService.printAllCars());
    }

    @Test
    void testPrintAllCarsEmpty() {
        // Проверяем, что метод не выбрасывает исключений при пустом репозитории
        assertDoesNotThrow(() -> carService.printAllCars());
    }
}
