package info.jab.aoc2024.day14;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

// Robot record to store position and velocity
record Robot(int x, int y, int vx, int vy) {
    private static final Pattern ROBOT_PATTERN = Pattern.compile("p=(-?\\d+),(-?\\d+) v=(-?\\d+),(-?\\d+)");

    // Parse a single robot's data from input string
    static Robot of(String line) {
        Matcher matcher = ROBOT_PATTERN.matcher(line);
        if (!matcher.matches()) {
            throw new IllegalArgumentException("Invalid robot: " + line);
        }
        return new Robot(
                Integer.parseInt(matcher.group(1)),
                Integer.parseInt(matcher.group(2)),
                Integer.parseInt(matcher.group(3)),
                Integer.parseInt(matcher.group(4)));
    }
}
