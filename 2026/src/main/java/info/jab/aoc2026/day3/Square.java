package info.jab.aoc2026.day3;

import com.putoet.grid.Point;
import java.util.Comparator;
import java.util.List;

/** Immutable square represented by its four perimeter points. */
record Square(List<Point> points) {

    Square {
        points = List.copyOf(points);
    }

    static Square of(final List<Point> points) {
        return new Square(points);
    }

    private List<Point> canonicalPoints() {
        return points.stream()
                .sorted(Comparator.comparingInt(Point::y).thenComparingInt(Point::x))
                .toList();
    }

    @Override
    public boolean equals(final Object other) {
        return other instanceof Square square && canonicalPoints().equals(square.canonicalPoints());
    }

    @Override
    public int hashCode() {
        return canonicalPoints().hashCode();
    }
}
