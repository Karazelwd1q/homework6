import java.util.ArrayList;
import java.util.Calendar;

public class Main {
    public static void main(String[] args) {
        // Тестовые данные
        Car[] cars = {
            new Car(1, "Toyota", "Camry", 2018, "Black", 25000, "AB1234"),
            new Car(2, "Honda", "Civic", 2019, "White", 22000, "CD5678"),
            new Car(3, "Toyota", "Corolla", 2015, "Red", 20000, "EF9012"),
            new Car(4, "Toyota", "RAV4", 2020, "Blue", 30000, "GH3456")
        };

        // Тестирование метода getCarByBrend
        Car[] toyotaCars = getCarByBrend(cars, "Toyota");
        System.out.println("Найдено машин Toyota: " + toyotaCars.length);

        // Тестирование метода getCarByBrendAndYearOperational
        Car[] oldToyotaCars = getCarByBrendAndYearOperational(cars, "Toyota", 5);
        System.out.println("Найдено машин Toyota старше 5 лет: " + oldToyotaCars.length);
    }

    public static Car[] getCarByBrend(Car[] cars, String brend) {
        ArrayList<Car> result = new ArrayList<>();
        for (Car car : cars) {
            if (car.getBrand().equalsIgnoreCase(brend)) {
                result.add(car);
            }
        }
        return result.toArray(new Car[0]);
    }

    public static Car[] getCarByBrendAndYearOperational(Car[] cars, String brend, int years) {
        ArrayList<Car> result = new ArrayList<>();
        int currentYear = Calendar.getInstance().get(Calendar.YEAR);
        
        for (Car car : cars) {
            if (car.getBrand().equalsIgnoreCase(brend) && (currentYear - car.getYear()) > years) {
                result.add(car);
            }
        }
        return result.toArray(new Car[0]);
    }
}