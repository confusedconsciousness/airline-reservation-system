package org.example;

import org.example.seats.Seat;
import org.example.services.BookingService;
import org.example.services.FlightService;
import org.example.services.PassengerService;

import java.util.Optional;

public class Driver {

    public static void main (String[] args) {
        FlightService flightService = new FlightService();
        PassengerService passengerService = new PassengerService();
        BookingService bookingService = new BookingService(flightService, passengerService);
        flightService.addFlight("20-08-2025",
                "Bangalore",
                "Delhi",
                "FFT215",
                "Indigo",
                3422.1,
                20);

        flightService.addFlight("20-08-2025",
                "Bangalore",
                "Patna",
                "FF6363",
                "Air India",
                1799.0,
                20);


        passengerService.addPassenger("John",
                "Doe",
                "john@gmail.com",
                "9999999999");


        Optional<Ticket> ticket = bookingService.bookFlight("Bangalore",
                "Patna",
                "20-08-2025",
                "FF6363",
                Seat.SeatType.BUSINESS, "john@gmail.com");

        System.out.println(ticket.isPresent());

    }
}
