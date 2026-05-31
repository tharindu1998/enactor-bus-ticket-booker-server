package org.ticket_booker.utils;

import org.ticket_booker.exception.ValidationException;
import org.ticket_booker.models.JourneyInfo;
import org.ticket_booker.models.TripType;

public class JourneyTimeUtil {

    public static JourneyInfo build(
            TripType tripType,
            String origin,
            String destination) {

        JourneyInfo info = new JourneyInfo();

        info.setTripType(tripType);
        info.setOrigin(origin);
        info.setDestination(destination);

        if (tripType == TripType.FORWARD) {
            info.setDepartureTime("08:00 AM");
            info.setArrivalTime("12:00 PM");
        } else if (tripType == TripType.RETURN) {
            info.setDepartureTime("05:00 PM");
            info.setArrivalTime("09:00 PM");
        } else {
            throw new ValidationException("Invalid trip type");
        }

        return info;
    }
}
