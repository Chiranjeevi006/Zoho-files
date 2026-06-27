package Assignment;
public class Scooter extends Vehicle {
    Scooter(double distanceTravelled, double fuelConsumed) {
        super(distanceTravelled,fuelConsumed);
    }
    public double calculateMileage() {
        return distanceTravelled / fuelConsumed;
    }
}