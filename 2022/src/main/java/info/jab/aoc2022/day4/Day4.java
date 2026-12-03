package info.jab.aoc2022.day4;

import com.putoet.resources.ResourceLines;
import info.jab.aoc.Day;
import java.util.HashSet;
import java.util.List;
import java.util.function.Function;
import java.util.stream.IntStream;

/**
 * Solution for AOC 2022, Day 4
 * https://adventofcode.com/2022/day/4
 *
 */
public class Day4 implements Day<Long> {

    // @formatter:off
    private Function<String, List<Integer>> toListOfIntegers = arr -> {
        int separatorIndex = arr.indexOf('-');
        return IntStream
                .rangeClosed(Integer.parseInt(arr.substring(0, separatorIndex)),
                        Integer.parseInt(arr.substring(separatorIndex + 1)))
                .boxed()
                .toList();
    };

    // @formatter:on

    private record Tuple(List<Integer> part1, List<Integer> part2) {}

    private Function<String, Tuple> toTuple = param -> {
        int separatorIndex = param.indexOf(',');
        return new Tuple(toListOfIntegers.apply(param.substring(0, separatorIndex)),
                toListOfIntegers.apply(param.substring(separatorIndex + 1)));
    };

    @Override
    public Long getPart1Result(String fileName) {
        // @formatter:off
        Function<Tuple, Boolean> detectSubsets = tuple ->
            tuple.part1().containsAll(tuple.part2())
                || tuple.part2().containsAll(tuple.part1());

        return ResourceLines.list("/" + fileName)
                .stream()
                .map(toTuple)
                .map(detectSubsets)
                .filter(value -> value)
                .count();
        // @formatter:on
    }

    @Override
    public Long getPart2Result(String fileName) {
        /*
         * Detect if 2 Arrays Overlaps
         */
        Function<Tuple, Boolean> detectOverlap = tuple -> {
            HashSet<Integer> set2 = new HashSet<>();
            set2.addAll(tuple.part1());
            set2.retainAll(tuple.part2());

            return !set2.isEmpty();
        };

        // @formatter:off
        return ResourceLines
                .list("/" + fileName)
                .stream()
                .map(toTuple)
                .map(detectOverlap)
                .filter(value -> value)
                .count();
        // @formatter:on
    }
}
