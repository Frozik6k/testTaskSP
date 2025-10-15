package com.gridnine.testing;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class FilterDepartsBeforeNowExcludeTest {

    @Test
    void departsBeforeNow_ruleExcludesPastDeparture() {
        LocalDateTime departure = LocalDateTime.now().minusDays(2);
        LocalDateTime arrival = LocalDateTime.now().minusDays(1);
        Segment segment = new Segment(departure, arrival);
        List<Segment>  segmentList = new ArrayList<>();
        segmentList.add(segment);

        Flight flight = new Flight(segmentList);
        FilterFlight filter = new FilterDepartsBeforeNowExclude();

        assertFalse(filter.filter(flight));
    }
}
