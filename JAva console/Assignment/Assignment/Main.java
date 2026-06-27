package Assignment;
public class Main {
    public static void main(String[] args) {
        Scooter scooter = new Scooter(120, 4);
        Bike bike = new Bike(200, 5);
        ElectricScooter eScooter = new ElectricScooter(100, 2);

        System.out.println("Scooter Mileage: " + scooter.calculateMileage());
        System.out.println("Bike Mileage: " + bike.calculateMileage());
        System.out.println("Electric Scooter Mileage: " + eScooter.calculateMileage());
    }
}
