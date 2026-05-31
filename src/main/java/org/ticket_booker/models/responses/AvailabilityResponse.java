package org.ticket_booker.models.responses;

import java.util.List;

public class AvailabilityResponse {

    private boolean available;

    private List<String> seatNumbers; // bcz there can be multiple seats booked

    private int pricePerTicket;

    private int totalPrice;

    private String quoteId;


    public AvailabilityResponse() {
    }

    public AvailabilityResponse(boolean available, List<String> seatNumbers, int pricePerTicket, int totalPrice, String quoteId) {
        this.available = available;
        this.seatNumbers = seatNumbers;
        this.pricePerTicket = pricePerTicket;
        this.totalPrice = totalPrice;
        this.quoteId = quoteId;
    }


    public boolean isAvailable() {
        return this.available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public List<String> getSeatNumbers() {
        return this.seatNumbers;
    }

    public void setSeatNumbers(List<String> seatNumbers) {
        this.seatNumbers = seatNumbers;
    }

    public int getPricePerTicket() {
        return this.pricePerTicket;
    }

    public void setPricePerTicket(int pricePerTicket) {
        this.pricePerTicket = pricePerTicket;
    }

    public int getTotalPrice() {
        return this.totalPrice;
    }

    public void setTotalPrice(int totalPrice) {
        this.totalPrice = totalPrice;
    }

    public String getQuoteId() {
        return this.quoteId;
    }

    public void setQuoteId(String quoteId) {
        this.quoteId = quoteId;
    }


}
