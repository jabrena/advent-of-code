package info.jab.aoc2026.day2;

import com.putoet.resources.ResourceLines;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

/** Visualizes the waypoint traversal used to solve Day 2 Part 1. */
public final class Day2Visualization extends Application {

    private static final String WAYPOINTS = "roygbv";
    private String program;
    private Canvas canvas;
    private Label status;
    private int step;
    private int position;
    private int distance;

    @Override
    public void start(final Stage stage) {
        program = ResourceLines.list("/day2/day2-input.txt").stream()
                .map(String::strip).reduce("", String::concat);
        canvas = new Canvas(820, 620);
        status = new Label();
        final Button next = new Button("Step");
        final Button complete = new Button("Complete");
        final Button reset = new Button("Reset");
        next.setOnAction(event -> processNext());
        complete.setOnAction(event -> { while (step < program.length()) processNext(); });
        reset.setOnAction(event -> reset());
        final HBox controls = new HBox(8, next, complete, reset);
        controls.setAlignment(Pos.CENTER);
        final VBox root = new VBox(10, canvas, status, controls);
        root.setPadding(new Insets(16));
        reset();
        stage.setTitle("AoC 2026 Day 2 - Waypoint Visualization");
        stage.setScene(new Scene(root, 860, 720));
        stage.show();
    }

    private void processNext() {
        if (step >= program.length()) return;
        final int next = WAYPOINTS.indexOf(program.charAt(step));
        final int delta = (next - position + WAYPOINTS.length()) % WAYPOINTS.length();
        distance += delta == 0 ? WAYPOINTS.length() : delta;
        position = next;
        step++;
        draw();
    }

    private void reset() {
        step = 0;
        position = 0;
        distance = 0;
        draw();
    }

    private void draw() {
        final GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.setFill(Color.WHITESMOKE);
        gc.fillRect(0, 0, canvas.getWidth(), canvas.getHeight());
        final double centerX = 410, centerY = 300, radius = 210;
        gc.setStroke(Color.LIGHTGRAY);
        gc.strokeOval(centerX - radius, centerY - radius, radius * 2, radius * 2);
        for (int index = 0; index < WAYPOINTS.length(); index++) {
            final double angle = -Math.PI / 2 + index * 2 * Math.PI / WAYPOINTS.length();
            final double x = centerX + Math.cos(angle) * radius;
            final double y = centerY + Math.sin(angle) * radius;
            gc.setFill(index == position ? Color.DARKORANGE : Color.STEELBLUE);
            gc.fillOval(x - 25, y - 25, 50, 50);
            gc.setFill(Color.WHITE);
            gc.fillText(String.valueOf(WAYPOINTS.charAt(index)), x - 4, y + 5);
        }
        final double angle = -Math.PI / 2 + position * 2 * Math.PI / WAYPOINTS.length();
        gc.setStroke(Color.DARKORANGE);
        gc.setLineWidth(4);
        gc.strokeLine(centerX, centerY, centerX + Math.cos(angle) * (radius - 30),
                centerY + Math.sin(angle) * (radius - 30));
        status.setText("Step " + step + " / " + program.length() + " · distance: " + distance
                + " · current waypoint: " + WAYPOINTS.charAt(position));
    }

    public static void main(final String[] args) {
        launch(args);
    }
}
