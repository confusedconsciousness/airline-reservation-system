package org.example.seats;

import org.example.Passenger;

public class Premium extends Seat {
    public Premium (
            String number,
            double baseFare,
            Passenger passenger
    ) {
        super(SeatType.PREMIUM, number, baseFare, passenger);
    }

    @Override
    public double getFare () {
        return 2 * super.getFare();
    }
}
