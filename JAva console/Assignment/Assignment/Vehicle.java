package Assignment;
public class Vehicle {
    protected double distanceTravelled;
    protected double fuelConsumed;
    Vehicle(double distanceTravelled,double fuelConsumed){
        this.distanceTravelled=distanceTravelled;
        this.fuelConsumed=fuelConsumed;
    }
    Vehicle(double distanceTravelled){
        this.distanceTravelled=distanceTravelled;
    }
    public double calculateMileage() {
        return distanceTravelled/fuelConsumed;
    }
}
