package info.jab.aoc2026.day2;

import info.jab.aoc.Day;

/**
 * https://adventofcode.com/2026/day/2
 */
public final class Day2 implements Day<Long> {

    private final WaypointRobot waypointRobot = new WaypointRobot();

    @Override
    public Long getPart1Result(final String fileName) {
        return waypointRobot.solve(fileName);
    }

    @Override
    public Long getPart2Result(final String fileName) {
        return waypointRobot.solveWithRearrangement(fileName);
    }
}
