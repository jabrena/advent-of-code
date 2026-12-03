package info.jab.aoc2024.day13;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

record Prize(long x, long y) {
    private static final Pattern PRIZE_PATTERN = Pattern.compile("Prize: X=(\\d+), Y=(\\d+)");

    public static Prize of(String in) {
        Matcher matcher = PRIZE_PATTERN.matcher(in);
        if (!matcher.matches()) {
            throw new IllegalArgumentException("Invalid prize: " + in);
        }
        return new Prize(Long.parseLong(matcher.group(1)), Long.parseLong(matcher.group(2)));
    }
}
