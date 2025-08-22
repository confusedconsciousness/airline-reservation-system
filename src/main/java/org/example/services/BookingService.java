package org.example.services;

import org.example.Flight;
import org.example.Passenger;
import org.example.Ticket;
import org.example.exceptions.FlightNotFoundException;
import org.example.exceptions.PassengerNotFoundException;
import org.example.seats.Seat;
import org.example.seats.SeatType;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.logging.Logger;

public class BookingService {
    private final Logger log = Logger.getLogger(BookingService.class.getName());
    private final AtomicInteger ticketCounter = new AtomicInteger(0);
    private final Map<String, Ticket> tickets = new ConcurrentHashMap<>();
    private final FlightService flightService;
    private final PassengerService passengerService;

    public BookingService(FlightService flightService,
                          PassengerService passengerService) {
        this.flightService = flightService;
        this.passengerService = passengerService;
    }

    public Optional<Ticket> bookSeatsInFlight(String date,
                                              String origin,
                                              String destination,
                                              String flightNumber,
                                              SeatType seatType,
                                              String email) {
        Passenger passenger = passengerService.getPassengerByEmail(email);
        if (passenger == null) {
            throw new PassengerNotFoundException("Passenger with email: " + email + "doesn't exists");
        }
        Flight flight = flightService.getFlightByNumber(date, origin, destination, flightNumber);
        if (flight == null) {
            throw new FlightNotFoundException("Flight with number: " + flightNumber + "doesn't exists");
        }

        synchronized (flight) {
            List<Seat> availableSeats = flight.getSeats().values().stream()
                                              .filter(seat -> seat.getType() == seatType && seat.getPassenger() == null)
                                              .toList();
            if (availableSeats.isEmpty()) {
                log.info("No available seats of type " + seatType + " on flight " + flightNumber);
                return Optional.empty();
            }
            Seat seat = availableSeats.getFirst();
            seat.setPassenger(passenger);
            flight.assignSeat(seat.getNumber(), seat);
            Ticket ticket = new Ticket(generateTicketId(), passenger.getFirstName(), flight.getFlightNumber(),
                    seat.getNumber(), seat.getFare());
            tickets.put(ticket.getTicketId(), ticket);
            log.info("Seat " + seat.getNumber() + " booked successfully for passenger " + passenger.getEmail() + " on" +
                    " flight " + flight.getFlightNumber());
            return Optional.of(ticket);
        }
    }

    private Ticket getTicketById(String ticketId) {
        return tickets.get(ticketId);
    }


    private String generateTicketId() {
        return "TK" + ticketCounter.incrementAndGet();
    }
}
