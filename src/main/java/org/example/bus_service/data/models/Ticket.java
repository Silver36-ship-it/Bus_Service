package org.example.bus_service.data.models;

import lombok.Data;
import lombok.ToString;
import org.springframework.data.annotation.Id;

import java.time.LocalDateTime;

@Data
@ToString
public class Ticket {
    @Id
    String id;
    Booking booking;
    LocalDateTime issuedAt;
}
