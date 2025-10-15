package com.gridnine.testing;

import java.time.Duration;
import java.util.function.Predicate;

public interface FilterFlight {
    boolean filter(Flight flight);
}
