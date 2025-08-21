package org.example.services;

import org.example.Flight;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class FlightService {
    // date -> schedule -> flights
    // for e.g. on 20th August 2023, there are 2 flights from Mumbai to Delhi
    // {"20-08-2025" -> {"Mumbai:Delhi" -> [Flight1, Flight2]}}
    private final Map<String, Map<String, List<Flight>>> flights = new ConcurrentHashMap<>();

    public Flight addFlight (String date,
                             String origin,
                             String destination,
                             String flightNumber,
                             String airline,
                             double baseFare,
                             int totalSeats) {
        Flight flight = new Flight();
        flight.setFlightNumber(flightNumber);
        flight.setAirline(airline);
        flight.setOrigin(origin);
        flight.setDestination(destination);
        flight.setBaseFare(baseFare);
        flight.setTotalSeats(totalSeats);
        // initialize the seats
        flight.seedSeats();

        flights.computeIfAbsent(date, k -> new ConcurrentHashMap<>())
               .computeIfAbsent(origin + ":" + destination, k -> new ArrayList<>()).add(flight);

        return flight;
    }

    public List<Flight> getFlights (String date,
                                    String origin,
                                    String destination) {
        return flights.getOrDefault(date, new ConcurrentHashMap<>())
                      .getOrDefault(origin + ":" + destination, new ArrayList<>());
    }

    public Flight getFlightByNumber (String date,
                                     String origin,
                                     String destination,
                                     String flightNumber) {
        List<Flight> flightList = getFlights(date, origin, destination);
        return flightList.stream().filter(flight -> flight.getFlightNumber().equals(flightNumber)).findFirst()
                         .orElse(null);
    }

    public void cancelFlight (String date,
                              String origin,
                              String destination,
                              String flightNumber) {
        // get the schedule for the given date
        Map<String, List<Flight>> schedule = flights.get(date);
        if (schedule != null) {
            List<Flight> flightList = schedule.get(origin + ":" + destination);
            if (flightList != null) {
                flightList.removeIf(flight -> flight.getFlightNumber().equals(flightNumber));
                if (flightList.isEmpty()) {
                    schedule.remove(origin + ":" + destination);
                }
            }
        }
    }

}
