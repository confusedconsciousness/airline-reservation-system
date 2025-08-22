package org.example.exceptions;

public class PassengerNotFoundException extends IllegalStateException {
    public PassengerNotFoundException(String message) {
        super(message);
    }
}
