package info.jab.aoc2026.day3;

import com.putoet.grid.Point;

/** An unordered pair of tree points considered as a potential square side. */
record Side(Point first, Point second) {

    int rowDelta() {
        return second.y() - first.y();
    }

    int columnDelta() {
        return second.x() - first.x();
    }
}
