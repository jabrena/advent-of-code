package info.jab.aoc2026.day1;

import com.putoet.resources.ResourceLines;
import info.jab.aoc.Solver;
import java.util.Comparator;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/** Solves Day 1 by finding the three most or least common container IDs. */
final class DustyShed implements Solver<Long> {

    @Override
    public Long solvePartOne(final String fileName) {
        return productOfThree(fileName, Map.Entry.<Long, Long>comparingByValue(Comparator.reverseOrder())
                .thenComparing(Map.Entry.comparingByKey(Comparator.reverseOrder())));
    }

    @Override
    public Long solvePartTwo(final String fileName) {
        return productOfThree(fileName, Map.Entry.<Long, Long>comparingByValue()
                .thenComparing(Map.Entry.comparingByKey()));
    }

    private Long productOfThree(final String fileName, final Comparator<Map.Entry<Long, Long>> comparator) {
        final Map<Long, Long> frequencies = ResourceLines.list(fileName).stream()
                .filter(line -> !line.isBlank())
                .map(String::strip)
                .map(Long::parseLong)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        return frequencies.entrySet().stream()
                .sorted(comparator)
                .limit(3)
                .mapToLong(Map.Entry::getKey)
                .reduce(1L, Math::multiplyExact);
    }
}
