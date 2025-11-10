import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Car[] cars = {
            new Car(1, "Toyota", "Camry", 2020, "Black", 25000, "AB1234"),
            new Car(2, "Honda", "Civic", 2019, "White", 22000, "CD5678"),
            new Car(3, "Toyota", "Corolla", 2021, "Red", 20000, "EF9012")
        };

        Car[] toyotaCars = getCarByBrend(cars, "Toyota");
        System.out.println("Найдено машин Toyota: " + toyotaCars.length);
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
}