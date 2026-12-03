package info.jab.aoc2026.day3;

import com.putoet.grid.Point;
import java.util.List;
import java.util.stream.IntStream;

/** Immutable rectangular forest map. */
record Forest(List<String> rows) {

    Forest {
        final List<String> immutableRows = List.copyOf(rows);
        rows = immutableRows;
        if (!immutableRows.isEmpty()
                && immutableRows.stream().anyMatch(row -> row.length() != immutableRows.get(0).length())) {
            throw new IllegalArgumentException("Forest map must be rectangular");
        }
    }

    int height() {
        return rows.size();
    }

    int width() {
        return rows.isEmpty() ? 0 : rows.get(0).length();
    }

    boolean containsTree(final Point point) {
        return point.y() >= 0 && point.y() < height()
                && point.x() >= 0 && point.x() < width()
                && rows.get(point.y()).charAt(point.x()) == '#';
    }

    List<Point> trees() {
        return IntStream.range(0, height()).boxed()
                .flatMap(row -> IntStream.range(0, width())
                        .filter(column -> rows.get(row).charAt(column) == '#')
                        .mapToObj(column -> Point.of(column, row)))
                .toList();
    }
}
