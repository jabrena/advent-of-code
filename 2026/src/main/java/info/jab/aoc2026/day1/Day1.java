package info.jab.aoc2026.day1;

import info.jab.aoc.Day;

/**
 * https://adventofcode.com/2026/day/1
 */
public final class Day1 implements Day<Long> {

    private final DustyShed dustyShed = new DustyShed();

    @Override
    public Long getPart1Result(final String fileName) {
        return dustyShed.solvePartOne(fileName);
    }

    @Override
    public Long getPart2Result(final String fileName) {
        return dustyShed.solvePartTwo(fileName);
    }
}
