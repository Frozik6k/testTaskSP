package com.gridnine.testing;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;

public class FilterSegmentArrivesBeforeDepartsTest {
    @Test
    void segmentArrivesBeforeDeparts_ruleFindsInvalidSegment() {
        LocalDateTime departure = LocalDateTime.now().minusDays(2);
        LocalDateTime arrival = LocalDateTime.now().minusDays(3);
        Segment segment = new Segment(departure, arrival);
        List<Segment> segmentList = new ArrayList<>();
        segmentList.add(segment);

        Flight flight = new Flight(segmentList);
        FilterFlight filter = new FilterSegmentArrivesBeforeDeparts();

        assertFalse(filter.filter(flight));
    }
}
