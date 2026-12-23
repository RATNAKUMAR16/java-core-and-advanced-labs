package io.github.ratnakumar16.labs.core;

import java.util.*;
import java.util.stream.Collectors;

public final class CollectionsGenericsStreams {
    public record Reading(String sensorId, String type, double value) { }

    public static <T extends Comparable<T>> T maxOf(List<T> values) {
        if (values == null || values.isEmpty()) throw new IllegalArgumentException("List must not be empty");
        return values.stream().max(Comparator.naturalOrder()).orElseThrow();
    }

    public static Map<String, Double> averageByType(List<Reading> readings) {
        return readings.stream()
                .collect(Collectors.groupingBy(
                        Reading::type,
                        TreeMap::new,
                        Collectors.averagingDouble(Reading::value)
                ));
    }

    public static Set<String> uniqueSortedSensors(List<Reading> readings) {
        return readings.stream()
                .map(Reading::sensorId)
                .collect(Collectors.toCollection(TreeSet::new));
    }
}
