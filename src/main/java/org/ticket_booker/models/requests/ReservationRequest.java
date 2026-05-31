package org.ticket_booker.models.requests;

import org.ticket_booker.models.TripType;

public class ReservationRequest {

    private TripType tripType;

    private String quoteId;

    private String origin;

    private String destination;

    private int passengerCount;

    private int paymentAmount;

    public ReservationRequest() {
    }

    public ReservationRequest(TripType tripType, String quoteId, String origin, String destination, int passengerCount, int paymentAmount) {
        this.tripType = tripType;
        this.quoteId = quoteId;
        this.origin = origin;
        this.destination = destination;
        this.passengerCount = passengerCount;
        this.paymentAmount = paymentAmount;
    }

    public TripType getTripType() {
        return tripType;
    }

    public void setTripType(TripType tripType) {
        this.tripType = tripType;
    }

    public String getQuoteId() {
        return quoteId;
    }

    public void setQuoteId(String quoteId) {
        this.quoteId = quoteId;
    }

    public String getOrigin() {
        return origin;
    }

    public void setOrigin(String origin) {
        this.origin = origin;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public int getPassengerCount() {
        return passengerCount;
    }

    public void setPassengerCount(int passengerCount) {
        this.passengerCount = passengerCount;
    }

    public int getPaymentAmount() {
        return paymentAmount;
    }

    public void setPaymentAmount(int paymentAmount) {
        this.paymentAmount = paymentAmount;
    }
}