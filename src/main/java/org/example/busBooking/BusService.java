package org.example.busBooking;

public interface BusService {

    void searchBus(String startingPoint, String destination);
    void bookTicket(int busId, int seats);
    void cancelTicket(int bookingId);
}
