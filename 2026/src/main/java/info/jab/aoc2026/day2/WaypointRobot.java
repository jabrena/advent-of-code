package info.jab.aoc2026.day2;

import com.putoet.resources.ResourceLines;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.function.UnaryOperator;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/** Solves the waypoint traversal described in Day 2 Part 1. */
final class WaypointRobot {

    private static final String WAYPOINTS = "roygbv";

    long solve(final String fileName) {
        final String program = readProgram(fileName);

        return program.chars()
                .mapToObj(value -> (char) value)
                .map(this::transitionTo)
                .reduce(UnaryOperator.identity(),
                        (first, second) -> state -> second.apply(first.apply(state)))
                .apply(new TraversalState(0, 0, Map.of()))
                .distance();
    }

    long solveWithRearrangement(final String fileName) {
        final String program = readProgram(fileName);
        final Map<Character, Long> remaining = program.chars()
                .mapToObj(value -> (char) value)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        final TraversalState initialState = new TraversalState(0, 0, remaining);
        return Stream.iterate(initialState, state -> true, this::move)
                .limit((long) program.length() + 1)
                .reduce((first, last) -> last)
                .map(TraversalState::distance)
                .orElse(0L);
    }

    private TraversalState move(final TraversalState state) {
        final Map.Entry<Character, Long> instruction = state.remaining().entrySet().stream()
                .max(Comparator.comparingInt(entry -> distanceTo(
                        state.currentWaypoint(), waypointIndex(entry.getKey()))))
                .orElseThrow();
        final int nextWaypoint = waypointIndex(instruction.getKey());
        final int distance = distanceTo(state.currentWaypoint(), nextWaypoint);

        final Map<Character, Long> remaining = new HashMap<>(state.remaining());
        if (instruction.getValue() == 1) {
            remaining.remove(instruction.getKey());
        } else {
            remaining.put(instruction.getKey(), instruction.getValue() - 1);
        }
        return new TraversalState(nextWaypoint, state.distance() + distance, remaining);
    }

    private UnaryOperator<TraversalState> transitionTo(final char instruction) {
        final int nextWaypoint = waypointIndex(instruction);
        return state -> new TraversalState(
                nextWaypoint,
                state.distance() + distanceTo(state.currentWaypoint(), nextWaypoint),
                state.remaining());
    }

    private String readProgram(final String fileName) {
        return ResourceLines.list(fileName).stream()
                .map(String::strip)
                .filter(line -> !line.isEmpty())
                .reduce("", String::concat);
    }

    private int waypointIndex(final char instruction) {
        final int waypoint = WAYPOINTS.indexOf(instruction);
        if (waypoint < 0) {
            throw new IllegalArgumentException("Unknown waypoint color: " + instruction);
        }
        return waypoint;
    }

    private int distanceTo(final int currentWaypoint, final int nextWaypoint) {
        final int distance = (nextWaypoint - currentWaypoint + WAYPOINTS.length())
                % WAYPOINTS.length();
        return distance == 0 ? WAYPOINTS.length() : distance;
    }

    private record TraversalState(int currentWaypoint, long distance, Map<Character, Long> remaining) {
    }
}
