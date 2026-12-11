package es.dam.fx;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class RouteTest {
    @Test void square() {
        var p = java.util.List.of(new Route.P(0, 0), new Route.P(100, 0), new Route.P(100, 100), new Route.P(0, 100));
        assertEquals(400, Route.length(p),.001);
    }
    @Test void invalid() {
        assertThrows(IllegalArgumentException.class, () -> new Route.P(Double.NaN, 0));
    }
    @Test void roundTrip() throws Exception {
        var path = java.nio.file.Files.createTempFile("route", ".csv");
        try {
            var p = java.util.List.of(new Route.P(2, 3));
            Route.save(path, p);
            assertEquals(p, Route.read(path, () -> false, n -> {
            }));
        } finally {
            java.nio.file.Files.deleteIfExists(path);
        }
    }
}
