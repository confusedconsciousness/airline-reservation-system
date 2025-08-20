package org.example;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Ticket {
    private String ticketId;
    private String passengerName;
    private String flightNumber;
    private String seatNumber;
    private double fare;
}
