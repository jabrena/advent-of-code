package info.jab.aoc2026.day3;

import info.jab.aoc.Day;

/**
 * https://adventofcode.com/2026/day/3
 */
public final class Day3 implements Day<Long> {

    private final ForestAnalyzer forestAnalyzer = new ForestAnalyzer();

    @Override
    public Long getPart1Result(final String fileName) {
        return forestAnalyzer.countSquares(fileName);
    }

    @Override
    public Long getPart2Result(final String fileName) {
        return forestAnalyzer.countRotatedSquares(fileName);
    }
}
