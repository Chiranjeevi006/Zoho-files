package Assignment;
public class Bike extends Vehicle {
    Bike(double distanceTravelled, double fuelConsumed) {
        super(distanceTravelled,fuelConsumed);
    }

    public double calculateMileage() {
        return distanceTravelled / fuelConsumed;
    }
}