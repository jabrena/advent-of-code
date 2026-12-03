package info.jab.aoc2023.day2;

import com.google.common.base.Splitter;
import com.putoet.resources.ResourceLines;
import info.jab.aoc.Day;
import java.util.Locale;
import java.util.function.Function;
import java.util.function.Predicate;

/**
 * Solution for AOC 2023, Day 2
 * https://adventofcode.com/2023/day/2
 *
 */
public class Day2 implements Day<Long> {

    enum CubeColor {
        RED(12),
        GREEN(13),
        BLUE(14);

        private final int maxValue;

        CubeColor(int maxValue) {
            this.maxValue = maxValue;
        }

        int getMaxValue() {
            return maxValue;
        }

        static CubeColor getColorFromName(String colorName) {
            return switch (colorName.toLowerCase(Locale.ROOT)) {
                case "red" -> RED;
                case "green" -> GREEN;
                case "blue" -> BLUE;
                default -> throw new RuntimeException("Katakroker");
            };
        }
    }

    Predicate<String> isValidGame = game -> {
        for (String cubeSet : Splitter.on(';').split(gameData(game))) {
            var cubeSetParts = Splitter.on(',').split(cubeSet);
            for (String item : cubeSetParts) {
                String trimmedItem = item.trim();
                int separatorIndex = trimmedItem.indexOf(' ');
                int value = Integer.parseInt(trimmedItem.substring(0, separatorIndex));
                String colorName = trimmedItem.substring(separatorIndex + 1).trim();

                CubeColor cubeColor = CubeColor.getColorFromName(colorName);
                int maxValue = cubeColor.getMaxValue();

                if (value > maxValue) {
                    return false;
                }
            }
        }
        return true;
    };

    Function<String, Long> extractGameId = param -> {
        String header = param.substring(0, param.indexOf(':'));
        return Long.valueOf(header.substring(header.indexOf(' ') + 1).trim());
    };

    // @formatter:off

    @Override
    public Long getPart1Result(String fileName) {
        return ResourceLines.list("/" + fileName).stream()
            .filter(isValidGame)
            .map(extractGameId)
            .reduce(0L, Long::sum);
    }

    // @formatter:on

    Function<String, Long> calculatePower = param -> {
        long red = 0L;
        long green = 0L;
        long blue = 0L;

        for (String cubeSet : Splitter.on(';').split(gameData(param))) {
            for (String item : Splitter.on(',').split(cubeSet)) {
                String trimmedItem = item.trim();
                int separatorIndex = trimmedItem.indexOf(' ');
                int value = Integer.parseInt(trimmedItem.substring(0, separatorIndex));
                String color = trimmedItem.substring(separatorIndex + 1).trim();

                switch (color) {
                    case "red" -> red = Math.max(red, value);
                    case "green" -> green = Math.max(green, value);
                    case "blue" -> blue = Math.max(blue, value);
                    default -> throw new RuntimeException("Katakroker");
                }
            }
        }
        return red * green * blue;
    };

    private static String gameData(String game) {
        return game.substring(game.indexOf(':') + 1);
    }

    // @formatter:off

    @Override
    public Long getPart2Result(String fileName) {
        return ResourceLines.list("/" + fileName).stream()
            .map(calculatePower)
            .reduce(0L, Long::sum);
    }
    // @formatter:on

}
