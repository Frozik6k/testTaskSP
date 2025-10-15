package com.gridnine.testing;

import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;

public class FilterTotalGroundTimeExceedsTest {

    @Test
    public void totalGroundTimeExceeds_excludesWhenMoreThanTwoHours() {
        LocalDateTime departure = LocalDateTime.now().minusDays(10);
        LocalDateTime arrival = departure.plusHours(3);
        Segment segment = new Segment(departure, arrival);
        List<Segment> segmentList = new ArrayList<>();
        segmentList.add(segment);

        departure = arrival.plusHours(2);
        arrival = departure.minusDays(4);
        segment = new Segment(departure, arrival);
        segmentList.add(segment);

        Flight flight = new Flight(segmentList);
        FilterFlight filter = new FilterTotalGroundTimeExceeds(Duration.ofHours(2));

        assertFalse(filter.filter(flight));
    }
}
