package com.gridnine.testing;

import java.time.Duration;
import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {
        System.out.println("Перелеты где исключены вылеты до текущего момента");
        FlightBuilder.createFlights()
                .stream()
                .filter(flight -> new FilterDepartsBeforeNowExclude().filter(flight))
                .peek(System.out::println)
                .toList();

        System.out.println();
        System.out.println("Перелеты где исключены вылеты где сегменты с датой раньше даты вылета");
        FlightBuilder.createFlights()
                .stream()
                .filter(flight -> new FilterSegmentArrivesBeforeDeparts().filter(flight))
                .peek(System.out::println)
                .toList();

        System.out.println();
        System.out.println("Перелеты где исключены вылеты где общее время на земле превышает 2 часа");
        FlightBuilder.createFlights()
                .stream()
                .filter(flight -> new FilterTotalGroundTimeExceeds(Duration.ofHours(2)).filter(flight))
                .peek(System.out::println)
                .toList();
    }
}