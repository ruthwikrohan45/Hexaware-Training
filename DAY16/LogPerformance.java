import java.nio.file.*;
import java.io.*;
import java.util.*;
import java.util.stream.*;

public class LogPerformance {

    // Stream version

    public static long streamVersion(String file) throws IOException {

        try (Stream<String> lines = Files.lines(Path.of(file))) {

            return lines
                .map(LogFileReader::parseLine)
                .flatMap(Optional::stream)
                .filter(e -> e.level().equalsIgnoreCase("ERROR"))
                .count();
        }
    }


    // Loop version

    public static long loopVersion(String file) throws IOException {

        long count = 0;

        try (BufferedReader br =
                 Files.newBufferedReader(Path.of(file))) {

            String line;

            while ((line = br.readLine()) != null) {

                Optional<LogEntry> entry =
                    LogFileReader.parseLine(line);

                if (entry.isPresent() &&
                    entry.get().level().equalsIgnoreCase("ERROR")) {

                    count++;
                }
            }
        }

        return count;
    }


    // Parallel Stream version

    public static long parallelStreamVersion(String file)
            throws IOException {

        try (Stream<String> lines = Files.lines(Path.of(file))) {

            return lines
                .parallel()
                .map(LogFileReader::parseLine)
                .flatMap(Optional::stream)
                .filter(e -> e.level().equalsIgnoreCase("ERROR"))
                .count();
        }
    }
}
