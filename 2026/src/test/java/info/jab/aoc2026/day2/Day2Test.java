package info.jab.aoc2026.day2;

import static org.assertj.core.api.BDDAssertions.then;

import org.junit.jupiter.api.Test;

class Day2Test {

    @Test
    void should_solve_day2_part1() {
        final var day2 = new Day2();

        final var result = day2.getPart1Result("/day2/day2-input.txt");

        then(result).isEqualTo(3600L);
    }

    @Test
    void should_solve_day2_part2_examples() {
        final var day2 = new Day2();

        then(day2.getPart2Result("/day2/day2-input-part2-example-1.txt")).isEqualTo(32L);
        then(day2.getPart2Result("/day2/day2-input-part2-example-2.txt")).isEqualTo(33L);
        then(day2.getPart2Result("/day2/day2-input-part2-example-3.txt")).isEqualTo(55L);
        then(day2.getPart2Result("/day2/day2-input-part2-example-4.txt")).isEqualTo(103L);
    }

    @Test
    void should_solve_day2_part2() {
        final var day2 = new Day2();

        final var result = day2.getPart2Result("/day2/day2-input.txt");

        then(result).isEqualTo(5911L);
    }
}
