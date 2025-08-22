package org.example.exceptions;

public class FlightNotFoundException extends IllegalStateException {
    public FlightNotFoundException(String message) {
        super(message);
    }
}
