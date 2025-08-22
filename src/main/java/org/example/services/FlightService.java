package org.example.services;

import org.example.Flight;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

public class FlightService {
    /*
    {
    "20-08-2025": {
        "Mumbai:Delhi": [
            "F1",
            "F2"
        ],
        "Mumbai:Patna": [
            "F2",
            "F3"
        ]
    },
    "21-08-2025": {
        "Bangalore:Delhi": [
            "F1",
            "F4"
        ]
    }
}  */
    // date -> (origin:destination -> flights)
    private final Map<String, Map<String, List<Flight>>> flights = new ConcurrentHashMap<>();

    public Flight addFlight(String date,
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
               .computeIfAbsent(origin + ":" + destination, k -> new CopyOnWriteArrayList<>()).add(flight);

        return flight;
    }

    public List<Flight> getFlights(String date,
                                   String origin,
                                   String destination) {
        return flights.getOrDefault(date, new ConcurrentHashMap<>())
                      .getOrDefault(origin + ":" + destination, new ArrayList<>());
    }

    public Flight getFlightByNumber(String date,
                                    String origin,
                                    String destination,
                                    String flightNumber) {
        List<Flight> flightList = getFlights(date, origin, destination);
        return flightList.stream().filter(flight -> flight.getFlightNumber().equals(flightNumber)).findFirst()
                         .orElse(null);
    }

    public void cancelFlight(String date,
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
