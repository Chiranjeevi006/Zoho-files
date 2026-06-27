package model;

import java.util.*;

public class Taxi {
    public int taxiId;
    public char currentPoint = 'A';
    public int freeTime = 0;
    public int totalEarnings = 0;
    public List<Booking> bookings = new ArrayList<>();

    public Taxi(int id) {
        this.taxiId = id;
    }
}
