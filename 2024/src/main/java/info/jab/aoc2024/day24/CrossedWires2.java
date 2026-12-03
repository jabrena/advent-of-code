package info.jab.aoc2024.day24;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import com.putoet.resources.ResourceLines;

class CrossedWires2 {

    private record Gate(String input1, String operation, String input2, String output) {
    }

    public String solvePartTwo(String fileName) {
        List<String> input = ResourceLines.list(fileName);

        // Find the index where the second part begins
        int splitIndex = input.indexOf("");

        // Skip the first part and filter out any empty lines
        List<String> secondPart = input.stream().skip((long) splitIndex + 1).filter(line -> !line.isEmpty()).toList();

        // Process the second part and collect all wrong elements
        Set<String> wrong = secondPart.stream()
                .flatMap(line -> process(input, line).stream())
                .collect(Collectors.toSet());

        return String.join(",", wrong.stream().sorted().toList());
    }

    private Set<String> process(List<String> input, String line) {
        Set<String> wrong = new HashSet<>();
        Gate gate = parseGate(line);

        // Checking for correctness.
        if (gate.output().startsWith("z") && !gate.operation().equals("XOR") && !gate.output().equals("z45")) {
            wrong.add(gate.output());
        }
        if (gate.operation().equals("XOR") &&
                !List.of("x", "y", "z").contains(gate.output().substring(0, 1)) &&
                !List.of("x", "y", "z").contains(gate.input1().substring(0, 1)) &&
                !List.of("x", "y", "z").contains(gate.input2().substring(0, 1))) {
            wrong.add(gate.output());
        }
        if (gate.operation().equals("AND") && !gate.input1().equals("x00") && !gate.input2().equals("x00")) {
            input.stream()
                 .filter(subline -> subline.contains(" -> "))
                 .map(CrossedWires2::parseGate)
                 .filter(subgate -> (gate.output().equals(subgate.input1()) || gate.output().equals(subgate.input2())) &&
                         !subgate.operation().equals("OR"))
                 .forEach(subgate -> wrong.add(gate.output()));
        }
        if (gate.operation().equals("XOR")) {
            input.stream()
                 .filter(subline -> subline.contains(" -> "))
                 .map(CrossedWires2::parseGate)
                 .filter(subgate -> (gate.output().equals(subgate.input1()) || gate.output().equals(subgate.input2())) &&
                         subgate.operation().equals("OR"))
                 .forEach(subgate -> wrong.add(gate.output()));
        }
        return wrong;
    }

    private static Gate parseGate(String line) {
        int firstSeparator = line.indexOf(' ');
        int secondSeparator = line.indexOf(' ', firstSeparator + 1);
        int arrow = line.indexOf(" -> ", secondSeparator + 1);
        return new Gate(
                line.substring(0, firstSeparator),
                line.substring(firstSeparator + 1, secondSeparator),
                line.substring(secondSeparator + 1, arrow),
                line.substring(arrow + 4));
    }
}
