package org.example;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.seats.Business;
import org.example.seats.Economy;
import org.example.seats.Premium;
import org.example.seats.Seat;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Flight {
    private String flightNumber;
    private String airline;
    private String origin;
    private String destination;
    private double baseFare;
    private int totalSeats;
    // number -> seats
    private Map<String, Seat> seats = new ConcurrentHashMap<>();

    public void seedSeats () {
        // say the total seats are 20, here 5% will be business class
        // 25% premium
        // rest will be economy class
        int business = (int) (totalSeats * 0.05);
        int premium = (int) (totalSeats * 0.25);

        for (int i = 1; i <= business; i++) {
            String seatNumber = "S" + i;
            seats.put(seatNumber, new Business(seatNumber, baseFare, null));
        }

        for (int i = business + 1; i < business + premium; i++) {
            String seatNumber = "S" + i;
            seats.put(seatNumber, new Premium(seatNumber, baseFare, null));
        }

        for (int i = business + premium + 1; i < totalSeats; i++) {
            String seatNumber = "S" + i;
            seats.put(seatNumber, new Economy(seatNumber, baseFare, null));
        }

    }

    public void addSeat (
            String number,
            Seat seat
    ) {
        seats.put(number, seat);
    }

    public synchronized void assignSeat (
            String number,
            Seat seat
    ) {
        seats.put(number, seat);
    }

    public boolean checkIfSeatAvailable (
            String number
    ) {
        return !seats.containsKey(number);
    }


}
