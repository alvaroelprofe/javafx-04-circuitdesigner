package es.dam.fx;
import java.util.*;
import java.nio.file.*;
import java.io.*;
public class Route {
    public record P(double x, double y) {
        public P {
            if (!Double.isFinite(x) || !Double.isFinite(y))throw new IllegalArgumentException("Coordenada no finita");
        }
        public double distance(P p) {
            return Math.hypot(x - p.x, y - p.y);
        }
    }
    public static List<Double> lengths(List<P> points) {
        List<Double> out = new ArrayList<>();
        if (points.size()<2)return out;
        for (int i = 0; i<points.size(); i++)out.add(points.get(i).distance(points.get((i + 1)%points.size())));
        return out;
    }
    public static double length(List<P> p) {
        return lengths(p).stream().mapToDouble(Double::doubleValue).sum();
    }
    public static List<P> read(Path file, java.util.function.BooleanSupplier cancelled, java.util.function.IntConsumer progress) throws IOException {
        List<P> out = new ArrayList<>();
        try (var r = Files.newBufferedReader(file)) {
            String line;
            int n = 0;
            while ((line = r.readLine()) != null) {
                if (cancelled.getAsBoolean())return List.of();
                n++;
                if (line.isBlank())continue;
                String[] fields = line.split(";", - 1);
                try {
                    if (fields.length != 2)throw new IllegalArgumentException();
                    out.add(new P(Double.parseDouble(fields[0]), Double.parseDouble(fields[1])));
                } catch (IllegalArgumentException ex) {
                    throw new IOException("Línea inválida: " + n, ex);
                }
                if (n%100 == 0)progress.accept(n);
            }
        }
        return List.copyOf(out);
    }
    public static void save(Path path, List<P> points) throws IOException {
        try (var w = Files.newBufferedWriter(path)) {
            for (P p:points) {
                w.write(p.x() + ";" + p.y());
                w.newLine();
            }
        }
    }
}
