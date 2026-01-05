package QUESTION_1;


/**
 * Write a description of class Bike here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Bike extends Vehicle {
    private int enginePower;

    public Bike(int vehicleId, String brand, double basePrice, int enginePower) {
        super(vehicleId, brand, basePrice);
        this.enginePower = enginePower;
    }

    public void displayVehicleInfo() {
        super.displayVehicleInfo();
        System.out.println("Engine Capacity: " + enginePower + " cc");
    }

    public double calculateFinalPrice() {
        double tax = super.calculateTax();
        return super.getBasePrice() + tax;
    }
}