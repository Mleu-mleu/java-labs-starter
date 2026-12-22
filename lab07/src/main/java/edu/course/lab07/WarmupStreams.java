package edu.course.lab07;

import java.util.Comparator;
import java.util.List;

public class WarmupStreams {
    public static List<String> normalizeAndSort(List<String> ist){
        return ist.stream()
                .filter(s -> s != null && !s.isBlank())
                .map(String :: toUpperCase)
                .sorted(Comparator.comparingInt(String::length)
                        .thenComparing(Comparator.naturalOrder()))
                .toList();
    }

}
