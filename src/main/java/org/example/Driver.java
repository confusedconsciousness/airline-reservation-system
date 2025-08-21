package org.example;

import org.example.seats.Seat;
import org.example.seats.SeatType;
import org.example.services.BookingService;
import org.example.services.FlightService;
import org.example.services.PassengerService;

public class Driver {

    public static void main (String[] args) {
        FlightService flightService = new FlightService();
        PassengerService passengerService = new PassengerService();
        BookingService bookingService = new BookingService(flightService, passengerService);
        Flight bangaloreToDelhiFlight = flightService.addFlight("20-08-2025",
                "Bangalore",
                "Delhi",
                "FFT215",
                "Indigo",
                3422.1,
                20);

        Flight bangaloreToPatnaFlight = flightService.addFlight("20-08-2025",
                "Bangalore",
                "Patna",
                "FF6363",
                "Air India",
                1799.0,
                20);


        Passenger john = passengerService.addPassenger("John",
                "Doe",
                "john@gmail.com",
                "9999999999");
        Passenger kishan = passengerService.addPassenger("Kishan",
                "Kumar",
                "kk@gmail.com",
                "1234567890");


        bookingService.bookFlight("Bangalore",
                "Patna",
                "20-08-2025",
                bangaloreToPatnaFlight.getFlightNumber(),
                SeatType.BUSINESS, john.getEmail()).ifPresent(System.out::println);
        bookingService.bookFlight("Bangalore",
                "Delhi",
                "20-08-2025",
                bangaloreToDelhiFlight.getFlightNumber(),
                SeatType.ECONOMY, kishan.getEmail()).ifPresent(System.out::println);


    }
}
