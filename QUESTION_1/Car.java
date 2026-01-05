package QUESTION_1;


/**
 * Write a description of class Car here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Car extends Vehicle {
    private int numberOfDoors;
    private String fuelType;

    public Car(int vehicleId, String brand, double basePrice, int numberOfDoors, String fuelType) {
        super(vehicleId, brand, basePrice);
        this.numberOfDoors = numberOfDoors;
        this.fuelType = fuelType;
    }

    @Override
    public void displayVehicleInfo() {
        super.displayVehicleInfo();
        System.out.println("Number of Doors: " + numberOfDoors);
        System.out.println("Fuel Type: " + fuelType);
    }

    public double calculateFinalPrice() {
        double tax = super.calculateTax();
        double luxury_Charge = (super.getBasePrice() + tax) * 0.05;
        return super.getBasePrice() + tax + luxury_Charge;
    }
}