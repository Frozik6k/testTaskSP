package com.gridnine.testing;

import java.time.LocalDateTime;

public class FilterDepartsBeforeNowExclude implements FilterFlight {
    @Override
    public boolean filter(Flight flight) {
        long count = flight.getSegments()
                .stream()
                .filter(segment -> segment.getDepartureDate().isBefore(LocalDateTime.now()))
                .count();
        return count == 0;
    }
}
