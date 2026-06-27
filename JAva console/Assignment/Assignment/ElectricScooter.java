package Assignment;
public class ElectricScooter extends Vehicle {
    private double batteryUsed;

    ElectricScooter(double distanceTravelled,double batteryUsed) {
        super(distanceTravelled);
        this.batteryUsed=batteryUsed;
    }
    public double calculateMileage() {
        return distanceTravelled / batteryUsed;
    }
}