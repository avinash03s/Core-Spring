package org.example.busBooking;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BusBookingConfiguration {

    @Bean(name = "bus1")
    public OnlineBookingService busBook1(){
        OnlineBookingService b1 = new OnlineBookingService();
        b1.searchBus("Beed","Pune");
        b1.bookTicket(1,18);
        b1.cancelTicket(1);
        return b1;
    }

//    @Bean(name = "bus2")
//    CounterBookingService busBook2(){
//        CounterBookingService counter = new CounterBookingService();
//        counter.searchBus("Mumbai","Pune");
//        counter.bookTicket(5,9);
//        counter.cancelTicket(5);
//        System.out.println();
//        return counter;
//    }
}
