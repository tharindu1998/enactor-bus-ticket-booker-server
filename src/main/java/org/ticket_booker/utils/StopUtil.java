package org.ticket_booker.utils;

import java.util.List;

import org.ticket_booker.exception.ValidationException;

public class StopUtil {

    public static final List<String> STOPS =
            List.of("A", "B", "C", "D");

    private StopUtil() {
    }

    public static int getStopIndex(String stop) {

        int index = STOPS.indexOf(stop);

        if (index == -1) {
            throw new ValidationException("Invalid stop: " + stop);
        }

        return index;
    }
}