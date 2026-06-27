package view;

import model.Booking;
import model.Taxi;

public class TaxiView {

    public void show(String msg) {
        System.out.println(msg);
    }

    public void printTaxi(Taxi taxi) {
        System.out.println("\nTaxi-" + taxi.taxiId + " Total Earnings: Rs." + taxi.totalEarnings);
        System.out.println("BookingID Customer From To Pickup Drop Amount");

        for (Booking b : taxi.bookings) {
            System.out.println(b.bookingId + "        " + b.customerId + "      "
                    + b.from + "    " + b.to + "   "
                    + b.pickupTime + "      " + b.dropTime + "   " + b.amount);
        }
    }
}
