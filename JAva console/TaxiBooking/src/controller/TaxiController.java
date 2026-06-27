package controller;

import model.Booking;
import model.Taxi;
import view.TaxiView;
import java.util.*;

public class TaxiController {

    private List<Taxi> taxis = new ArrayList<>();
    private TaxiView view;
    private int bookingId = 1;

    public TaxiController(int n, TaxiView view) {
        this.view = view;
        for (int i = 1; i <= n; i++) taxis.add(new Taxi(i));
    }

    public void bookTaxi(int customerId, char from, char to, int pickupTime) {

        List<Taxi> freeTaxis = new ArrayList<>();
        for (Taxi t : taxis)
            if (t.freeTime <= pickupTime)
                freeTaxis.add(t);

        if (freeTaxis.isEmpty()) {
            view.show("Booking rejected. No taxi available.");
            return;
        }

        Taxi selected = null;
        int minDist = Integer.MAX_VALUE, minEarn = Integer.MAX_VALUE;

        for (Taxi t : freeTaxis) {
            int dist = Math.abs(t.currentPoint - from);
            if (dist < minDist || (dist == minDist && t.totalEarnings < minEarn)) {
                minDist = dist;
                minEarn = t.totalEarnings;
                selected = t;
            }
        }

        int distance = Math.abs(from - to) * 15;
        int fare = (distance <= 5) ? 100 : 100 + (distance - 5) * 10;
        int dropTime = pickupTime + (distance / 15);

        Booking b = new Booking(bookingId++, customerId, from, to, pickupTime, dropTime, fare);

        selected.bookings.add(b);
        selected.totalEarnings += fare;
        selected.currentPoint = to;
        selected.freeTime = dropTime;

        view.show("Taxi can be allotted.");
        view.show("Taxi-" + selected.taxiId + " is allotted.");
    }

    public void showDetails() {
        for (Taxi t : taxis)
            if (!t.bookings.isEmpty())
                view.printTaxi(t);
    }
}
