package org.example.services;

import org.example.Flight;
import org.example.Passenger;
import org.example.Ticket;
import org.example.seats.Seat;
import org.example.seats.SeatType;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class BookingService {
    private final AtomicInteger ticketCounter = new AtomicInteger(0);
    private final Map<String, Ticket> tickets = new ConcurrentHashMap<>();
    private final FlightService flightService;
    private final PassengerService passengerService;

    public BookingService (FlightService flightService,
                           PassengerService passengerService) {
        this.flightService = flightService;
        this.passengerService = passengerService;
    }

    public Optional<Ticket> bookFlight (String origin,
                                        String destination,
                                        String date,
                                        String flightNumber,
                                        SeatType seatType,
                                        String email) {
        Passenger passenger = passengerService.getPassengerByEmail(email);
        if (passenger == null) {
            System.out.println("Passenger not found with email: " + email);
            return Optional.empty();
        }
        Flight flight = flightService.getFlightByNumber(date, origin, destination, flightNumber);
        if (flight == null) {
            System.out.println("Flight not found for the given date, origin, destination and flight number");
            return Optional.empty();
        }

        List<Seat> availableSeats = flight.getSeats().values().stream()
                                          .filter(seat -> seat.getType() == seatType && seat.getPassenger() == null)
                                          .toList();
        if (availableSeats.isEmpty()) {
            System.out.println("No available seats of type " + seatType + " on flight " + flightNumber);
            return Optional.empty();
        }
        Seat seat = availableSeats.getFirst();
        // reserve this seat for the passenger
        synchronized (seat) {
            if (seat.getPassenger() == null) {
                seat.setPassenger(passenger);
                flight.assignSeat(seat.getNumber(), seat);
                Ticket ticket = new Ticket(generateTicketId(), passenger.getFirstName(), flight.getFlightNumber(),
                        seat.getNumber(), seat.getFare());
                tickets.put(ticket.getTicketId(), ticket);
                System.out.println("Seat " + seat.getNumber() + " booked successfully for passenger " + passenger.getEmail() + " on flight " + flight.getFlightNumber());
                return Optional.of(ticket);
            } else {
                System.out.println("Seat " + seat.getNumber() + " is already booked");
            }
        }
        return Optional.empty();
    }

    private Ticket getTicketById (String ticketId) {
        return tickets.get(ticketId);
    }


    private String generateTicketId () {
        return "TK" + ticketCounter.incrementAndGet();
    }
}
