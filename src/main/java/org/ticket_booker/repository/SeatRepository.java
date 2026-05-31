package org.ticket_booker.repository;

import org.ticket_booker.exception.InsufficientSeatsException;
import org.ticket_booker.models.Segment;

import java.util.*;

public class SeatRepository {

    // SeatMap 
    private final Map<String, Set<Segment>> seatMap = new LinkedHashMap<>();

    // global lock for thread safety
    private final Object LOCK = new Object();

    public SeatRepository() {
        initSeats();
    }

    private void initSeats() {
        for (int i = 1; i <= 10; i++) {
            seatMap.put(i + "A", new HashSet<>());
            seatMap.put(i + "B", new HashSet<>());
            seatMap.put(i + "C", new HashSet<>());
            seatMap.put(i + "D", new HashSet<>());
        }
    }

    // handling as atomic 
    public List<String> reserveSeats(List<Segment> segments, int count) {

        synchronized (LOCK) {

            List<String> available = new ArrayList<>();

            // Find available seats
            for (Map.Entry<String, Set<Segment>> entry : seatMap.entrySet()) {

                boolean occupied = false;

                for (Segment s : segments) {
                    if (entry.getValue().contains(s)) {
                        occupied = true;
                        break;
                    }
                }

                
                if (!occupied) {
                    available.add(entry.getKey());
                }

                // stop early when enough seats found
                if (available.size() == count) {
                    break;
                }
            }

            if (available.size() < count) {
                throw new InsufficientSeatsException(count);
            }

            for (String seat : available) {
                seatMap.get(seat).addAll(segments);
            }

            return available;
        }
    }
    // peek to check available seats.
    public List<String> peekAvailableSeats(List<Segment> segments) {

        List<String> available = new ArrayList<>();

        for (Map.Entry<String, Set<Segment>> entry : seatMap.entrySet()) {

            boolean occupied = false;

            for (Segment s : segments) {
                if (entry.getValue().contains(s)) {
                    occupied = true;
                    break;
                }
            }

            if (!occupied) {
                available.add(entry.getKey());
            }

        }

        return available;
    }
}