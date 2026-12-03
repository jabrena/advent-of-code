package info.jab.aoc2024.day13;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

record Button(int x, int y) {
    private static final Pattern BUTTON_PATTERN = Pattern.compile("Button [AB]: X\\+(\\d+), Y\\+(\\d+)");

    public static Button of(String in) {
        Matcher matcher = BUTTON_PATTERN.matcher(in);
        if (!matcher.matches()) {
            throw new IllegalArgumentException("Invalid button: " + in);
        }
        return new Button(Integer.parseInt(matcher.group(1)), Integer.parseInt(matcher.group(2)));
    }
}
