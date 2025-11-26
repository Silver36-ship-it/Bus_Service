package org.example.bus_service.data.models;

import lombok.Data;
import lombok.ToString;
import org.springframework.data.annotation.Id;

import java.time.LocalDateTime;

@Data
@ToString
public class Trip {
    @Id
    String id;
    Bus bus;
    Route route;
    LocalDateTime departureTime;
    LocalDateTime arrivalTime;
}
