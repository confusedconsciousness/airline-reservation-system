package org.example.services;

import org.example.Passenger;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class PassengerService {
    // email vs passenger
    private final Map<String, Passenger> passengers = new ConcurrentHashMap<>();

    public Passenger addPassenger (String firstName,
                                   String lastName,
                                   String email,
                                   String phoneNumber) {
        Passenger passenger = new Passenger(firstName, lastName, email, phoneNumber);
        passengers.put(email, passenger);
        return passenger;
    }

    public Passenger getPassengerByEmail (String email) {
        return passengers.get(email);
    }


}
