package org.example.busBooking;

public class OnlineBookingService implements BusService {



    OnlineBookingService(){}

    @Override
    public void searchBus(String startingPoint, String destination) {
        System.out.println("Searching buses online from " + startingPoint +"-"+"to"+"-"
        +destination);
    }

    @Override
    public void bookTicket(int busId, int seats) {
        System.out.println("Booking ticket online for bus Id : " + busId);
    }

    @Override
    public void cancelTicket(int bookingId) {
        System.out.println("Cancelling online booking Id : " + bookingId);
    }
}
