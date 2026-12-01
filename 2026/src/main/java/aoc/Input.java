package aoc;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Loads puzzle input from inputs/dayNN.txt. If the file is missing, it downloads it once
 * using your session cookie (env var AOC_SESSION or a file named .aoc-session) and caches it.
 */
public final class Input {
    public static final int YEAR = 2026;
    private static final String USER_AGENT = "github.com/YOUR_NAME/aoc2026 by YOUR_EMAIL";

    private Input() {}

    public static String forDay(int day) {
        Path file = Path.of("inputs", "day%02d.txt".formatted(day));
        try {
            if (Files.notExists(file)) {
                Files.createDirectories(file.getParent());
                Files.writeString(file, download(day));
            }
            return Files.readString(file).stripTrailing();
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException("Could not load input for day " + day, e);
        }
    }

    private static String download(int day) throws IOException, InterruptedException {
        String session = session();
        var request = HttpRequest.newBuilder(URI.create("https://adventofcode.com/%d/day/%d/input".formatted(YEAR, day)))
                .header("Cookie", "session=" + session)
                .header("User-Agent", USER_AGENT)
                .build();
        try (var client = HttpClient.newHttpClient()) {
            var response = client.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() != 200) {
                throw new IOException("HTTP " + response.statusCode() + ": " + response.body().strip());
            }
            return response.body();
        }
    }

    private static String session() throws IOException {
        String env = System.getenv("AOC_SESSION");
        if (env != null && !env.isBlank()) return env.strip();
        Path file = Path.of(".aoc-session");
        if (Files.exists(file)) return Files.readString(file).strip();
        throw new IllegalStateException(
                "No session cookie. Put it in .aoc-session or set AOC_SESSION (see README).");
    }
}
