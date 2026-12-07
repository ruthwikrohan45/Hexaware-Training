import java.util.*;
import java.util.stream.*;
import java.time.temporal.ChronoUnit;
import java.util.function.Function;

public class LogAnalytics {

    // TASK 2: First 10 distinct error messages

    public static void errorMessages(List<LogEntry> entries) {

        System.out.println("\nFirst 10 Distinct Error Messages:");

        entries.stream()
            .filter(e -> e.level().equalsIgnoreCase("ERROR"))
            .map(LogEntry::message)
            .sorted()
            .distinct()
            .limit(10)
            .forEach(System.out::println);
    }


    // TASK 3: Errors per hour

    public static void errorsPerHour(List<LogEntry> entries) {

        System.out.println("\nErrors Per Hour:");

        Map<java.time.LocalDateTime, Long> result =
            entries.stream()
                .filter(e -> e.level().equalsIgnoreCase("ERROR"))
                .collect(Collectors.groupingBy(
                    e -> e.timestamp().truncatedTo(ChronoUnit.HOURS),
                    Collectors.counting()
                ));

        result.forEach((hour, count) ->
            System.out.println(hour + " : " + count)
        );
    }


    // TASK 3: Average response time per service

    public static void averageResponseTime(List<LogEntry> entries) {

        System.out.println("\nAverage Response Time:");

        Map<String, Double> result =
            entries.stream()
                .collect(Collectors.groupingBy(
                    LogEntry::service,
                    Collectors.averagingDouble(LogEntry::responseTime)
                ));

        result.forEach((service, avg) ->
            System.out.println(service + " : " + avg)
        );
    }


    // TASK 4: Maximum response time using reduce()

    public static void maximumUsingReduce(List<LogEntry> entries) {

        Optional<LogEntry> result =
            entries.stream()
                .reduce((a, b) ->
                    a.responseTime() > b.responseTime() ? a : b
                );

        System.out.println("\nMaximum Response Time using reduce:");

        result.ifPresent(System.out::println);
    }


    // TASK 4: Maximum response time using max()

    public static void maximumUsingMax(List<LogEntry> entries) {

        Optional<LogEntry> result =
            entries.stream()
                .max(Comparator.comparingLong(LogEntry::responseTime));

        System.out.println("\nMaximum Response Time using max:");

        result.ifPresent(System.out::println);
    }


    // TASK 4: Service list using joining()

    public static void serviceList(List<LogEntry> entries) {

        String result =
            entries.stream()
                .map(LogEntry::service)
                .distinct()
                .sorted()
                .collect(Collectors.joining(", "));

        System.out.println("\nService List:");
        System.out.println(result);
    }
}
