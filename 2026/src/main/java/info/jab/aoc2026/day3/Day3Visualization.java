package info.jab.aoc2026.day3;

import com.putoet.grid.Point;
import com.putoet.resources.ResourceLines;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.util.Duration;

/** Visualizes the axis-aligned and rotated squares found in Day 3. */
public final class Day3Visualization extends Application {

    private static final int CANVAS_SIZE = 650;
    private final List<Square> axisAligned = new ArrayList<>();
    private final List<Square> rotated = new ArrayList<>();
    private String[] forest;
    private Canvas canvas;
    private Label status;
    private Slider intervalSlider;
    private Timeline animation;
    private boolean partTwo;
    private boolean showAll;
    private int selected;

    @Override
    public void start(final Stage stage) {
        forest = ResourceLines.list("/day3/day3-input.txt").stream()
                .map(String::strip).filter(line -> !line.isEmpty()).toArray(String[]::new);
        calculateSquares();
        canvas = new Canvas(CANVAS_SIZE, CANVAS_SIZE);
        status = new Label();
        final Button part1 = new Button("Part 1");
        final Button part2 = new Button("Part 2");
        final Button previous = new Button("Previous");
        final Button next = new Button("Next");
        final Button all = new Button("Show all");
        final Button play = new Button("Play");
        final Button pause = new Button("Pause");
        final Button reset = new Button("Reset");
        part1.setOnAction(event -> selectPart(false));
        part2.setOnAction(event -> selectPart(true));
        previous.setOnAction(event -> { selected = Math.max(0, selected - 1); showAll = false; draw(); });
        next.setOnAction(event -> { selected = Math.min(current().size() - 1, selected + 1); showAll = false; draw(); });
        all.setOnAction(event -> { showAll = true; draw(); });
        play.setOnAction(event -> playAnimation());
        pause.setOnAction(event -> pauseAnimation());
        reset.setOnAction(event -> resetAnimation());
        intervalSlider = new Slider(100, 2000, 500);
        intervalSlider.setShowTickLabels(true);
        intervalSlider.setShowTickMarks(true);
        intervalSlider.setPrefWidth(180);
        intervalSlider.valueProperty().addListener((observable, oldValue, newValue) -> {
            if (animation != null && animation.getStatus() == Animation.Status.RUNNING) {
                pauseAnimation();
                playAnimation();
            }
        });
        final Label intervalLabel = new Label("Interval (ms)");
        final HBox controls = new HBox(8, part1, part2, previous, next, all, play, pause, reset,
                intervalLabel, intervalSlider);
        controls.setAlignment(Pos.CENTER);
        final VBox root = new VBox(10, canvas, status, controls);
        root.setPadding(new Insets(16));
        draw();
        stage.setTitle("AoC 2026 Day 3 - Forest Square Visualization");
        stage.setScene(new Scene(root, 700, 740));
        stage.show();
    }

    private void selectPart(final boolean second) {
        pauseAnimation();
        partTwo = second;
        selected = 0;
        showAll = false;
        draw();
    }

    private void playAnimation() {
        if (current().isEmpty()) {
            return;
        }
        showAll = false;
        if (selected >= current().size() - 1) {
            selected = 0;
        }
        pauseAnimation();
        animation = new Timeline(new KeyFrame(Duration.millis(intervalSlider.getValue()),
                event -> advanceAnimation()));
        animation.setCycleCount(Animation.INDEFINITE);
        animation.play();
    }

    private void pauseAnimation() {
        if (animation != null) {
            animation.stop();
        }
    }

    private void resetAnimation() {
        pauseAnimation();
        selected = 0;
        showAll = false;
        draw();
    }

    private void advanceAnimation() {
        if (selected >= current().size() - 1) {
            pauseAnimation();
            return;
        }
        selected++;
        draw();
    }

    private List<Square> current() {
        return partTwo ? rotated : axisAligned;
    }

    private void draw() {
        final GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.setFill(Color.WHITESMOKE);
        gc.fillRect(0, 0, CANVAS_SIZE, CANVAS_SIZE);
        final double cell = (double) CANVAS_SIZE / forest[0].length();
        for (int row = 0; row < forest.length; row++) {
            for (int column = 0; column < forest[row].length(); column++) {
                if (forest[row].charAt(column) == '#') {
                    gc.setFill(Color.DARKGREEN);
                    gc.fillRect(column * cell, row * cell, Math.max(1, cell - .5), Math.max(1, cell - .5));
                }
            }
        }
        final List<Square> squares = current();
        final int first = showAll ? 0 : Math.min(selected, Math.max(0, squares.size() - 1));
        final int last = showAll ? squares.size() : Math.min(first + 1, squares.size());
        gc.setStroke(Color.DARKORANGE);
        gc.setLineWidth(showAll ? .7 : 2.5);
        for (int index = first; index < last; index++) {
            final List<Point> points = squares.get(index).points();
            for (int point = 0; point < 4; point++) {
                final Point from = points.get(point);
                final Point to = points.get((point + 1) % 4);
                gc.strokeLine((from.x() + .5) * cell, (from.y() + .5) * cell,
                        (to.x() + .5) * cell, (to.y() + .5) * cell);
            }
        }
        status.setText((partTwo ? "Part 2" : "Part 1") + " · " + squares.size() + " squares"
                + (showAll ? " · showing all" : " · selected " + (squares.isEmpty() ? 0 : selected + 1)));
    }

    private void calculateSquares() {
        final Set<String> axisKeys = new HashSet<>();
        final Set<String> rotatedKeys = new HashSet<>();
        for (int row = 0; row < forest.length; row++) {
            for (int column = 0; column < forest[row].length(); column++) {
                for (int side = 1; side < Math.min(forest.length - row, forest[row].length() - column); side++) {
                    if (tree(row, column) && tree(row + side, column) && tree(row, column + side)
                            && tree(row + side, column + side)) {
                        add(axisAligned, axisKeys, List.of(Point.of(column, row), Point.of(column, row + side),
                                Point.of(column + side, row + side), Point.of(column + side, row)));
                    }
                }
            }
        }
        final List<Point> trees = new ArrayList<>();
        for (int row = 0; row < forest.length; row++) {
            for (int column = 0; column < forest[row].length(); column++) {
                if (tree(row, column)) trees.add(Point.of(column, row));
            }
        }
        for (int first = 0; first < trees.size(); first++) {
            for (int second = first + 1; second < trees.size(); second++) {
                final Point p = trees.get(first), q = trees.get(second);
                final int dr = q.y() - p.y(), dc = q.x() - p.x();
                candidate(rotated, rotatedKeys, p, q, -dc, dr);
                candidate(rotated, rotatedKeys, p, q, dc, -dr);
            }
        }
    }

    private void candidate(final List<Square> squares, final Set<String> keys,
            final Point p, final Point q, final int rowOffset, final int columnOffset) {
        final Point r = Point.of(p.x() + columnOffset, p.y() + rowOffset);
        final Point s = Point.of(q.x() + columnOffset, q.y() + rowOffset);
        if (tree(r.y(), r.x()) && tree(s.y(), s.x())) add(squares, keys, List.of(p, q, s, r));
    }

    private void add(final List<Square> squares, final Set<String> keys, final List<Point> points) {
        final String key = points.stream().sorted(Comparator.comparingInt(Point::y)
                .thenComparingInt(Point::x)).toList().toString();
        if (keys.add(key)) squares.add(new Square(points));
    }

    private boolean tree(final int row, final int column) {
        return row >= 0 && row < forest.length && column >= 0 && column < forest[row].length()
                && forest[row].charAt(column) == '#';
    }

    public static void main(final String[] args) {
        launch(args);
    }

    private record Square(List<Point> points) { }
}
