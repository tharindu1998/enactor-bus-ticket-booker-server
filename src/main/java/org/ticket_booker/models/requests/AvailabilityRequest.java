package org.ticket_booker.models.requests;

import org.ticket_booker.models.TripType;

public class AvailabilityRequest {

    private String origin;
    private String destination;
    private int passengerCount;
    private TripType tripType;
    private String travelDate;
    
    public AvailabilityRequest() {
    }


    public AvailabilityRequest(String origin, String destination, int passengerCount, TripType tripType, String travelDate) {
        this.origin = origin;
        this.destination = destination;
        this.passengerCount = passengerCount;
        this.tripType = tripType;
        this.travelDate = travelDate;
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

    public int getPassengerCount() {
        return this.passengerCount;
    }

    public void setPassengerCount(int passengerCount) {
        this.passengerCount = passengerCount;
    }


    public TripType getTripType() {
        return this.tripType;
    }

    public void setTripType(TripType tripType) {
        this.tripType = tripType;
    }


    public String getTravelDate() {
        return this.travelDate;
    }

    public void setTravelDate(String travelDate) {
        this.travelDate = travelDate;
    }

}
