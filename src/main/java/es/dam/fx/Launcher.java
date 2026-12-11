package es.dam.fx;
import javafx.application.*;
import javafx.animation.*;
import javafx.beans.binding.*;
import javafx.beans.property.*;
import javafx.collections.*;
import javafx.collections.transformation.*;
import javafx.concurrent.*;
import javafx.fxml.*;
import javafx.geometry.*;
import javafx.scene.*;
import javafx.scene.canvas.*;
import javafx.scene.chart.*;
import javafx.scene.control.*;
import javafx.scene.input.*;
import javafx.scene.layout.*;
import javafx.scene.paint.*;
import javafx.scene.shape.*;
import javafx.stage.*;
import javafx.util.Duration;
import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.function.*;
import java.util.stream.*;
public class Launcher extends Application {
    public static void main(String[] args) {
        launch(args);
    }
    @Override public void start(Stage stage) throws Exception {
        List<Route.P> points = new ArrayList<>(List.of(new Route.P(100, 100), new Route.P(300, 100), new Route.P(300, 250)));
        Canvas canvas = new Canvas(680, 460);
        canvas.setFocusTraversable(true);
        double[] view = {
            1, 0, 0
        };
        int[] selected = {
            - 1
        };
        Label info = new Label();
        ProgressBar progress = new ProgressBar(0);
        Button save = new Button("Guardar"), load = new Button("Importar"), cancel = new Button("Cancelar");
        cancel.setDisable(true);
        CategoryAxis xAxis = new CategoryAxis();
        NumberAxis yAxis = new NumberAxis();
        BarChart<String, Number> chart = new BarChart<>(xAxis, yAxis);
        chart.setLegendVisible(false);
        chart.setAnimated(false);
        chart.setPrefWidth(300);
        ListView<String> segments = new ListView<>();
        segments.setPrefHeight(120);
        Runnable redraw = () -> {
            GraphicsContext g = canvas.getGraphicsContext2D();
            g.setTransform(1, 0, 0, 1, 0, 0);
            g.setFill(Color.WHITE);
            g.fillRect(0, 0, 680, 460);
            g.setTransform(view[0], 0, 0, view[0], view[1], view[2]);
            g.setLineWidth(2/view[0]);
            g.setStroke(Color.STEELBLUE);
            if (points.size()>1)for (int i = 0; i<points.size(); i++) {
                var a = points.get(i);
                var b = points.get((i + 1)%points.size());
                g.strokeLine(a.x(), a.y(), b.x(), b.y());
            }
            for (int i = 0; i<points.size(); i++) {
                var p = points.get(i);
                double r = 5/view[0];
                g.setFill(i == selected[0] ? Color.ORANGE:Color.NAVY);
                g.fillOval(p.x() - r, p.y() - r, r*2, r*2);
            }
            info.setText(String.format("%.1f m | %.0f%% | %d puntos", Route.length(points), view[0]*100, points.size()));
        };
        Runnable stats = () -> {
            XYChart.Series<String, Number> series = new XYChart.Series<>();
            List<String> labels = new ArrayList<>();
            var lengths = Route.lengths(points);
            for (int i = 0; i<Math.min(100, lengths.size()); i++) {
                series.getData().add(new XYChart.Data<>("" + (i + 1), lengths.get(i)));
                labels.add(String.format("%d: %.1f m", i + 1, lengths.get(i)));
            }
            chart.getData().setAll(List.of(series));
            segments.getItems().setAll(labels);
        };
        Runnable refresh = () -> {
            redraw.run();
            stats.run();
        };
        VBox side = new VBox(8, new Label("Primeros 100 tramos"), segments, chart);
        HBox content = new HBox(10, canvas, side);
        VBox root = new VBox(8, new HBox(8, save, load, cancel, progress), content, info);
        root.setPadding(new Insets(10));
        refresh.run();
        Scene scene = new Scene(root, 1010, 560);
        scene.getStylesheets().add(getClass().getResource("style.css").toExternalForm());
        stage.setTitle("CircuitDesigner");
        stage.setScene(scene);
        stage.show();
        // TODO: conversiones pantalla/mundo, selección por proximidad, arrastre y pan.
        // TODO: historial de instantáneas y atajos; Task de importación; guardar archivo.
    }
}
