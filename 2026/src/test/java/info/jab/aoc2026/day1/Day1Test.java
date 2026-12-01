package info.jab.aoc2026.day1;

import static org.assertj.core.api.BDDAssertions.then;

import org.junit.jupiter.api.Test;

class Day1Test {

    @Test
    void should_solve_day1_part1() {
        final var day1 = new Day1();

        final var result = day1.getPart1Result("/day1/day1-input.txt");

        then(result).isEqualTo(114404778L);
    }

    @Test
    void should_solve_day1_part1_with_sample() {
        final var day1 = new Day1();

        final var result = day1.getPart1Result("/day1/day1-input-sample.txt");

        then(result).isEqualTo(186276L);
    }

    @Test
    void should_solve_day1_part2() {
        final var day1 = new Day1();

        final var result = day1.getPart2Result("/day1/day1-input.txt");

        then(result).isEqualTo(301848182L);
    }

    @Test
    void should_solve_day1_part2_with_sample() {
        final var day1 = new Day1();

        final var result = day1.getPart2Result("/day1/day1-input-sample.txt");

        then(result).isEqualTo(193050L);
    }
}
