package org.example.bus_service.data.models;

import lombok.Data;
import lombok.ToString;
import org.springframework.data.annotation.Id;

@Data
@ToString
public class Payment {
    @Id
    String id;
    double amount;
    String bookingId;
    String paymentMethod;
    PaymentStatus status;
}
