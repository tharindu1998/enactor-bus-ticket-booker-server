package org.ticket_booker.service;

import java.util.List;
import java.util.UUID;

import org.ticket_booker.exception.ValidationException;
import org.ticket_booker.models.Segment;
import org.ticket_booker.models.requests.AvailabilityRequest;
import org.ticket_booker.models.responses.AvailabilityResponse;
import org.ticket_booker.repository.SeatRepository;
import org.ticket_booker.utils.PriceUtil;
import org.ticket_booker.utils.SegmentUtil;

public class AvailabilityService {

    private final SeatRepository seatRepository;

    public AvailabilityService(SeatRepository seatRepository) {
        this.seatRepository = seatRepository;
    }

    //only checking availability here, reserving is not done.
    public AvailabilityResponse checkSeatAvailability(AvailabilityRequest req) {

        if (req.getPassengerCount() > 40) {
            throw new ValidationException("Passenger count cannot exceed bus capacity of 40");
        }

        List<Segment> segments = SegmentUtil.getSegments(req.getOrigin(), req.getDestination(), req.getTripType());

        int pricePerTicket = PriceUtil.calculatePrice(req.getOrigin(), req.getDestination());

        // fetch currently available seats without reserving
        List<String> availableSeats = seatRepository.peekAvailableSeats(segments);

        boolean isEnoughSeatsAvailable = availableSeats.size() >= req.getPassengerCount();

        int totalPrice = isEnoughSeatsAvailable ? pricePerTicket * req.getPassengerCount() : 0;

        List<String> seatsToShow = isEnoughSeatsAvailable
        ? availableSeats.subList(0, req.getPassengerCount())
        : List.of(); // not returning all the available seats here I will only be returing The requested cunt
        
        String quoteId = UUID.randomUUID().toString();

        AvailabilityResponse response = new AvailabilityResponse(
                isEnoughSeatsAvailable,
                seatsToShow,
                pricePerTicket,
                totalPrice,
                quoteId);

        return response;

    }
}
