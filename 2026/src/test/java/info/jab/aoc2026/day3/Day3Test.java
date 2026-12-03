package info.jab.aoc2026.day3;

import static org.assertj.core.api.BDDAssertions.then;

import org.junit.jupiter.api.Test;

class Day3Test {

    @Test
    void should_solve_day3_part1() {
        final var day3 = new Day3();

        final var result = day3.getPart1Result("/day3/day3-input.txt");

        then(result).isEqualTo(290L);
    }

    @Test
    void should_solve_day3_part2() {
        final var day3 = new Day3();

        final var result = day3.getPart2Result("/day3/day3-input.txt");

        then(result).isEqualTo(1115L);
    }
}
