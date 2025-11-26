package org.example.bus_service.data.models;

import lombok.Data;
import lombok.ToString;
import org.springframework.data.annotation.Id;

@Data
@ToString
public class Driver {
    @Id
    String id;
    String name;
    String licenseNumber;
}
