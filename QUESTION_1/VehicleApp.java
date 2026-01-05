package QUESTION_1;

/**
 * Write a description of class VehicleApp here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class VehicleApp {
    public static void main(String[] args) {
        Car car = new Car(10, "Ford", 3500000, 2, "Diesel");
        Bike bike = new Bike(20, "Yamaha", 220000, 200);

        System.out.println("--- Car Details ---");
        car.displayVehicleInfo();
        System.out.println("Tax: Rs. " + car.calculateTax());
        System.out.println("Final Price: Rs. " + car.calculateFinalPrice());

        System.out.println("\n--- Bike Details ---");
        bike.displayVehicleInfo();
        System.out.println("Tax: Rs. " + bike.calculateTax());
        System.out.println("Final Price: Rs. " + bike.calculateFinalPrice());
    }
}
