package org.example.busBooking;

public class CounterBookingService implements BusService {

    CounterBookingService() {}

    @Override
    public void searchBus(String startingPoint, String destination) {
        System.out.println("checking bus register at counter");
    }

    @Override
    public void bookTicket(int busId, int seats) {
        System.out.println("Booking ticket at counter");
    }

    @Override
    public void cancelTicket(int bookingId) {
        System.out.println("Cancelling ticket at counter");
    }
}
