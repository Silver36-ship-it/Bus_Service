package org.example.bus_service.data.models;

public enum BusType {
    SMART_COACH("33 seats", 15000),
    EXECUTIVE_COACH("53 seats", 35000),
    BLAZER_BUS("13 seats", 5000);

private String busCapacity;
private double price;
BusType(String busCapacity, double price) {
    this.busCapacity = busCapacity;
    this.price = price;
}
public String getDescription() {
    return busCapacity;
}
public double getPrice() {
    return price;
}
}
