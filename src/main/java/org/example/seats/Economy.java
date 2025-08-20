package org.example.seats;

import org.example.Passenger;

public class Economy extends Seat {
    public Economy (
            String number,
            double baseFare,
            Passenger passenger
    ) {
        super(SeatType.ECONOMY, number, baseFare, passenger);
    }

    @Override
    public double getFare () {
        return 1 * super.getFare();
    }
}
