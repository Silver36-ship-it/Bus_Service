package org.example.bus_service.data.models;


import lombok.Data;
import lombok.ToString;

@Data
@ToString
public class Route {
    String id;
    Location origin;
    Location destination;
    double distance;
}
