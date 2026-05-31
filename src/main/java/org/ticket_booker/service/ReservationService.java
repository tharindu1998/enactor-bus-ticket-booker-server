package org.ticket_booker.service;

import java.util.List;
import java.util.UUID;

import org.ticket_booker.models.JourneyInfo;
import org.ticket_booker.models.Segment;
import org.ticket_booker.models.requests.ReservationRequest;
import org.ticket_booker.models.responses.ReservationResponse;
import org.ticket_booker.exception.PaymentMismatchException;
import org.ticket_booker.repository.SeatRepository;
import org.ticket_booker.utils.JourneyTimeUtil;
import org.ticket_booker.utils.PriceUtil;
import org.ticket_booker.utils.SegmentUtil;

public class ReservationService {

    private final SeatRepository seatRepository;

    public ReservationService(SeatRepository seatRepository) {
        this.seatRepository = seatRepository;
    }

    public ReservationResponse reserve(ReservationRequest req) {

        List<Segment> segments = SegmentUtil.getSegments(req.getOrigin(), req.getDestination(), req.getTripType());

        int price = PriceUtil.calculatePrice(req.getOrigin(), req.getDestination()) * req.getPassengerCount(); //recalculate price

        if (price != req.getPaymentAmount()) {
            throw new PaymentMismatchException(price, req.getPaymentAmount());
        }

        String reservationId = UUID.randomUUID().toString();

        List<String> seats = seatRepository.reserveSeats(segments, req.getPassengerCount());

        JourneyInfo journeyInfo = JourneyTimeUtil.build(req.getTripType(), req.getOrigin(), req.getDestination());

        ReservationResponse response = new ReservationResponse();
        response.setReservationNumber(reservationId);
        response.setSeatNumbers(seats);
        response.setJourneyInfo(journeyInfo);
        response.setTotalPrice(req.getPaymentAmount());

        return response;
    }
}