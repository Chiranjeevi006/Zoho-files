package main;

import controller.TaxiController;
import view.TaxiView;
import java.util.*;

public class TaxiBookingApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        TaxiView view = new TaxiView();
        TaxiController controller = new TaxiController(4, view);

        while (true) {
            try {
                System.out.println("\n1. Book Taxi");
                System.out.println("2. Display Taxi Details");
                System.out.println("3. Exit");
                System.out.print("Enter choice: ");

                int choice = sc.nextInt();

                if (choice == 1) {
                    System.out.print("Customer ID: ");
                    int cid = sc.nextInt();

                    System.out.print("Pickup Point (A-F): ");
                    char from = sc.next().toUpperCase().charAt(0);

                    System.out.print("Drop Point (A-F): ");
                    char to = sc.next().toUpperCase().charAt(0);

                    System.out.print("Pickup Time: ");
                    int time = sc.nextInt();

                    controller.bookTaxi(cid, from, to, time);

                } else if (choice == 2) {
                    controller.showDetails();
                } else if (choice == 3) {
                    System.out.println("Thank you");
                    break;
                } else {
                    System.out.println("Invalid choice");
                }
            } catch (Exception e) {
                System.out.println("Invalid input. Try again.");
                sc.nextLine();
            }
        }
        sc.close();
    }
}
