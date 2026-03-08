package org.example.busBooking;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class BookingMainApp {

    public static void main(String[] args) {

        /// xml based configuration
        ApplicationContext context = new ClassPathXmlApplicationContext("busConfig.xml");

        OnlineBookingService onlineBooking = context.getBean("OnlineBooking", OnlineBookingService.class);
        onlineBooking.searchBus("Pune", "Beed");
        onlineBooking.bookTicket(264, 45);
        onlineBooking.cancelTicket(200);
        System.out.println("---------------------------------------------------------------------------------");

        /// Java Based Configuration

        ApplicationContext context1 = new AnnotationConfigApplicationContext(BusBookingConfiguration.class);
        OnlineBookingService b1 = context1.getBean("bus1", OnlineBookingService.class);
        System.out.println(b1);
        System.out.println("---------------------------------------------------------------------------------");
    }
}
