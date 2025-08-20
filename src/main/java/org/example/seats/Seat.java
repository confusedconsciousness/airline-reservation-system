package org.example.seats;

import lombok.Data;
import org.example.Passenger;

@Data
public abstract class Seat {
    private double baseFare;
    private SeatType type;
    private String number;
    private Passenger passenger;

    public Seat (
            SeatType type,
            String number,
            double baseFare,
            Passenger passenger
    ) {
        this.type = type;
        this.number = number;
        this.baseFare = baseFare;
        this.passenger = passenger;
    }

    public double getFare () {
        return baseFare;
    }

    public enum SeatType {
        PREMIUM,
        BUSINESS,
        ECONOMY
    }

}
