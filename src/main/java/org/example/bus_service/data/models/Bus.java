package org.example.bus_service.data.models;

import lombok.Data;
import lombok.ToString;
import org.springframework.data.annotation.Id;

import java.util.List;

@Data
@ToString
public class Bus {
    @Id
    String id;
    String registrationNumber;
    List<Seat> seats;
    BusType type;
    String driverId;

}
