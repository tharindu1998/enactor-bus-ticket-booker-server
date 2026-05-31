package org.ticket_booker.utils;

public class PriceUtil {

    private static final int PRICE_PER_SEGMENT = 50;

    private PriceUtil() {
    }

    public static int calculatePrice(String origin, String destination) {

        int originIndex = StopUtil.getStopIndex(origin);
        int destinationIndex = StopUtil.getStopIndex(destination);

        return Math.abs(destinationIndex - originIndex) * PRICE_PER_SEGMENT;
    }
}