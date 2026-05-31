package org.ticket_booker.models;

import java.util.List;

public class Reservation {

    private String reservationID;

    private TripType tripType;

    private String origin;

    private String destination;

    private List<String> seatNumbers;

    private int totalPrice;


    public Reservation() {
    }

    public Reservation(String reservationID, TripType tripType, String origin, String destination, List<String> seatNumbers, int totalPrice) {
        this.reservationID = reservationID;
        this.tripType = tripType;
        this.origin = origin;
        this.destination = destination;
        this.seatNumbers = seatNumbers;
        this.totalPrice = totalPrice;
    }

    public String getreservationID() {
        return this.reservationID;
    }

    public void setreservationID(String reservationID) {
        this.reservationID = reservationID;
    }

    public TripType getTripType() {
        return this.tripType;
    }

    public void setTripType(TripType tripType) {
        this.tripType = tripType;
    }

    public String getOrigin() {
        return this.origin;
    }

    public void setOrigin(String origin) {
        this.origin = origin;
    }

    public String getDestination() {
        return this.destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public List<String> getSeatNumbers() {
        return this.seatNumbers;
    }

    public void setSeatNumbers(List<String> seatNumbers) {
        this.seatNumbers = seatNumbers;
    }

    public int getTotalPrice() {
        return this.totalPrice;
    }

    public void setTotalPrice(int totalPrice) {
        this.totalPrice = totalPrice;
    }

}
