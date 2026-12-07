import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Optional;
import java.util.List;
import java.util.stream.Stream;
import java.io.IOException;

public class LogFileReader {

    public static Optional<LogEntry> parseLine(String line) {

        try {
            String[] data = line.split(",", 6);

            if (data.length != 6) {
                return Optional.empty();
            }

            LogEntry entry = new LogEntry(
                java.time.LocalDateTime.parse(data[0]),
                data[1],
                data[2],
                Integer.parseInt(data[3]),
                Long.parseLong(data[4]),
                data[5]
            );

            return Optional.of(entry);

        } catch (Exception e) {
            return Optional.empty();
        }
    }

    public static List<LogEntry> readEntries(String file)
            throws IOException {

        try (Stream<String> lines = Files.lines(Path.of(file))) {

            return lines
                .map(LogFileReader::parseLine)
                .flatMap(Optional::stream)
                .toList();
        }
    }
}
