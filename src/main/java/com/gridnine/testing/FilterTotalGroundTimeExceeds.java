package com.gridnine.testing;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

public class FilterTotalGroundTimeExceeds implements FilterFlight {

    private final Duration thresholdGroundTime;

    public FilterTotalGroundTimeExceeds(Duration thresholdGroundTime) {
        this.thresholdGroundTime = thresholdGroundTime;
    }

    @Override
    public boolean filter(Flight flight) {
        return totalGroundTime(flight).compareTo(thresholdGroundTime) < 0;
    }

    private Duration totalGroundTime(Flight flight) {
        List<Segment> segments = flight.getSegments();
        if (segments.size() < 2) return Duration.ZERO;

        Duration total = Duration.ZERO;
        for (int i = 0; i < segments.size() - 1; i++) {
            LocalDateTime arrival = segments.get(i).getArrivalDate();
            LocalDateTime departure = segments.get(i + 1).getDepartureDate();
            total = total.plus(Duration.between(arrival, departure));
        }
        return total;
    }
}
