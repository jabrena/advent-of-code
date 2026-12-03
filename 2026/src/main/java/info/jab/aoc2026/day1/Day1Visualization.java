package info.jab.aoc2026.day1;

import com.putoet.resources.ResourceLines;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

/** Visualizes the frequencies used to solve Day 1. */
public final class Day1Visualization extends Application {

    private final List<Map.Entry<Long, Long>> frequencies = new ArrayList<>();
    private Canvas canvas;
    private Label status;
    private int visible;

    @Override
    public void start(final Stage stage) {
        final Map<Long, Long> counts = new HashMap<>();
        ResourceLines.list("/day1/day1-input.txt").stream()
                .map(String::strip).filter(line -> !line.isEmpty()).map(Long::parseLong)
                .forEach(value -> counts.merge(value, 1L, Long::sum));
        frequencies.addAll(counts.entrySet());
        frequencies.sort(Map.Entry.<Long, Long>comparingByValue().reversed()
                .thenComparing(Map.Entry.comparingByKey(Comparator.reverseOrder())));

        canvas = new Canvas(820, 620);
        status = new Label();
        final Button step = new Button("Show next ID");
        final Button all = new Button("Show all");
        final Button reset = new Button("Reset");
        step.setOnAction(event -> { visible = Math.min(frequencies.size(), visible + 1); draw(); });
        all.setOnAction(event -> { visible = frequencies.size(); draw(); });
        reset.setOnAction(event -> { visible = 0; draw(); });
        final javafx.scene.layout.HBox controls = new javafx.scene.layout.HBox(8, step, all, reset);
        controls.setAlignment(Pos.CENTER);
        final VBox root = new VBox(10, canvas, status, controls);
        root.setPadding(new Insets(16));
        draw();
        stage.setTitle("AoC 2026 Day 1 - Frequency Visualization");
        stage.setScene(new Scene(root, 860, 720));
        stage.show();
    }

    private void draw() {
        final GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.setFill(Color.WHITESMOKE);
        gc.fillRect(0, 0, canvas.getWidth(), canvas.getHeight());
        final double max = frequencies.isEmpty() ? 1 : frequencies.get(0).getValue();
        for (int index = 0; index < Math.min(visible, 20); index++) {
            final Map.Entry<Long, Long> entry = frequencies.get(index);
            final double y = 24 + index * 27.0;
            gc.setFill(index < 3 ? Color.DARKORANGE : Color.STEELBLUE);
            gc.fillRect(100, y, 680 * entry.getValue() / max, 19);
            gc.setFill(Color.BLACK);
            gc.fillText(entry.getKey() + " (" + entry.getValue() + ")", 8, y + 14);
        }
        final long product = frequencies.stream().limit(3).mapToLong(Map.Entry::getKey)
                .reduce(1L, Math::multiplyExact);
        status.setText("Showing " + Math.min(visible, 20) + " of " + frequencies.size()
                + " IDs · top-three product: " + product);
    }

    public static void main(final String[] args) {
        launch(args);
    }
}
