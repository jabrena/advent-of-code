package info.jab.aoc2024.day7;

import java.util.Arrays;

import com.putoet.resources.ResourceLines;

import info.jab.aoc.Solver;

public class BridgeRepair implements Solver<Long> {

    private sealed interface Operator permits Add, Multiply, Concatenate {
        long apply(long a, long b);
    }

    private record Add() implements Operator {
        @Override
        public long apply(long a, long b) {
            return a + b;
        }
    }

    private record Multiply() implements Operator {
        @Override
        public long apply(long a, long b) {
            return a * b;
        }
    }

    private record Concatenate() implements Operator {
        @Override
        public long apply(long a, long b) {
            return Long.parseLong(a + String.valueOf(b));
        }
    }

    private boolean recursive(long[] numbers, long target, int pos, long current, boolean part2) {
        // Base case: check if we are at the last position
        if (pos == numbers.length - 1) {
            return current == target;
        }

        long nextNumber = numbers[pos + 1];

        // Try each operator
        Operator[] operators = part2
            ? new Operator[]{new Add(), new Multiply(), new Concatenate()}
            : new Operator[]{new Add(), new Multiply()};

        for (Operator op : operators) {
            if (recursive(numbers, target, pos + 1, op.apply(current, nextNumber), part2)) {
                return true;
            }
        }
        return false;
    }

    public Long calculateResult(String fileName, boolean allowConcat) {
        return ResourceLines.list(fileName).stream()
            .filter(line -> {
                int separatorIndex = line.indexOf(':');
                long target = Long.parseLong(line.substring(0, separatorIndex).trim());
                long[] numbers = Arrays.stream(line.substring(separatorIndex + 1).trim().split(" "))
                        .mapToLong(Long::parseLong).toArray();
                return recursive(numbers, target, 0, numbers[0], allowConcat);
            })
            .mapToLong(line -> Long.parseLong(line.substring(0, line.indexOf(':')).trim()))
            .sum();
    }

    @Override
    public Long solvePartOne(String fileName) {
        return calculateResult(fileName, false);
    }

    @Override
    public Long solvePartTwo(String fileName) {
        return calculateResult(fileName, true);
    }
}
