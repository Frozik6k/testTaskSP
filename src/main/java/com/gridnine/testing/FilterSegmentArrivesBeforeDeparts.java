package com.gridnine.testing;

public class FilterSegmentArrivesBeforeDeparts implements FilterFlight {
    @Override
    public boolean filter(Flight flight) {
        long count = flight.getSegments()
                .stream()
                .filter(segment -> segment.getArrivalDate().isBefore(segment.getDepartureDate()))
                .count();
        return count == 0;
    }
}
