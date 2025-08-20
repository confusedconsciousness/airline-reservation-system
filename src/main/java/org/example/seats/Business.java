package org.example.seats;

import org.example.Passenger;


public class Business extends Seat {

    public Business (
            String number,
            double baseFare,
            Passenger passenger
    ) {
        super(SeatType.BUSINESS, number, baseFare, passenger);
    }

    @Override
    public double getFare () {
        return 5 * super.getFare();
    }
}
