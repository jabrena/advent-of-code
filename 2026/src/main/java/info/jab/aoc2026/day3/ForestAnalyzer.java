package info.jab.aoc2026.day3;

import com.putoet.resources.ResourceLines;
import com.putoet.grid.Point;
import java.util.List;
import java.util.Optional;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/** Counts squares in the forest using immutable values and pure transformations. */
final class ForestAnalyzer {

    long countSquares(final String fileName) {
        return axisAlignedSquares(readForest(fileName)).size();
    }

    long countRotatedSquares(final String fileName) {
        return rotatedSquares(readForest(fileName)).size();
    }

    private List<Square> axisAlignedSquares(final Forest forest) {
        return IntStream.range(0, forest.height()).boxed()
                .flatMap(row -> IntStream.range(0, forest.width()).boxed()
                        .flatMap(column -> IntStream.range(1,
                                        Math.min(forest.height() - row, forest.width() - column))
                                .mapToObj(side -> axisAlignedSquare(forest, row, column, side))))
                .flatMap(Optional::stream)
                .toList();
    }

    private Optional<Square> axisAlignedSquare(final Forest forest, final int row,
            final int column, final int side) {
        final List<Point> points = List.of(
                Point.of(column, row),
                Point.of(column, row + side),
                Point.of(column + side, row + side),
                Point.of(column + side, row));
        return points.stream().allMatch(forest::containsTree)
                ? Optional.of(Square.of(points))
                : Optional.empty();
    }

    private List<Square> rotatedSquares(final Forest forest) {
        final List<Point> trees = forest.trees();
        return IntStream.range(0, trees.size()).boxed()
                .flatMap(first -> IntStream.range(first + 1, trees.size())
                        .mapToObj(second -> new Side(trees.get(first), trees.get(second))))
                .flatMap(side -> Stream.of(
                                new Offset(-side.columnDelta(), side.rowDelta()),
                                new Offset(side.columnDelta(), -side.rowDelta()))
                        .map(offset -> rotatedSquare(forest, side, offset)))
                .flatMap(Optional::stream)
                .distinct()
                .toList();
    }

    private Optional<Square> rotatedSquare(final Forest forest, final Side side, final Offset offset) {
        final Point first = side.first();
        final Point second = side.second();
        final Point third = Point.of(second.x() + offset.column(), second.y() + offset.row());
        final Point fourth = Point.of(first.x() + offset.column(), first.y() + offset.row());
        final List<Point> points = List.of(first, second, third, fourth);
        return points.stream().allMatch(forest::containsTree)
                ? Optional.of(Square.of(points))
                : Optional.empty();
    }

    private Forest readForest(final String fileName) {
        return new Forest(ResourceLines.list(fileName).stream()
                .map(String::strip)
                .filter(row -> !row.isEmpty())
                .toList());
    }

}
