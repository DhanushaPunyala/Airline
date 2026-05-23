package com.example.airline.dto;

import java.time.Instant;

public class FlightReservation {
    private String id;
    private String passengerName;
    private String flightNumber;
    private String seat;
    private Instant timestamp;

    public FlightReservation() {
    }

    public FlightReservation(String id, String passengerName, String flightNumber, String seat, Instant timestamp) {
        this.id = id;
        this.passengerName = passengerName;
        this.flightNumber = flightNumber;
        this.seat = seat;
        this.timestamp = timestamp;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getPassengerName() {
        return passengerName;
    }

    public void setPassengerName(String passengerName) {
        this.passengerName = passengerName;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public void setFlightNumber(String flightNumber) {
        this.flightNumber = flightNumber;
    }

    public String getSeat() {
        return seat;
    }

    public void setSeat(String seat) {
        this.seat = seat;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Instant timestamp) {
        this.timestamp = timestamp;
    }

    @Override
    public String toString() {
        return "FlightReservation{" +
                "id='" + id + '\'' +
                ", passengerName='" + passengerName + '\'' +
                ", flightNumber='" + flightNumber + '\'' +
                ", seat='" + seat + '\'' +
                ", timestamp=" + timestamp +
                '}';
    }
}

