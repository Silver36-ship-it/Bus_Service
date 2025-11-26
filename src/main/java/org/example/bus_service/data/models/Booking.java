package org.example.bus_service.data.models;

import lombok.Data;
import lombok.ToString;
import org.springframework.data.annotation.Id;

import java.time.LocalDateTime;
import java.util.List;

@Data
@ToString
public class Booking {
    @Id
    String id;
    Passenger passenger;
    Trip trip;
    List<Seat> seats;
    double totalAmount;
    BookingStatus status;
    LocalDateTime bookingDate;
}
