import java.io.IOException;

public class Main {

    public static void main(String[] args) throws IOException {

        String file = "server.log";

        // Read log file
        var entries = LogFileReader.readEntries(file);

        System.out.println("Total Valid Log Entries: " + entries.size());


        // TASK 2
        LogAnalytics.errorMessages(entries);


        // TASK 3
        LogAnalytics.errorsPerHour(entries);

        LogAnalytics.averageResponseTime(entries);


        // TASK 4
        LogAnalytics.maximumUsingReduce(entries);

        LogAnalytics.maximumUsingMax(entries);

        LogAnalytics.serviceList(entries);


        // TASK 5: Performance comparison

        System.out.println("\nPerformance Comparison:");

        long start = System.currentTimeMillis();

        long streamCount =
            LogPerformance.streamVersion(file);

        long streamTime =
            System.currentTimeMillis() - start;


        start = System.currentTimeMillis();

        long loopCount =
            LogPerformance.loopVersion(file);

        long loopTime =
            System.currentTimeMillis() - start;


        start = System.currentTimeMillis();

        long parallelCount =
            LogPerformance.parallelStreamVersion(file);

        long parallelTime =
            System.currentTimeMillis() - start;


        System.out.println("Stream Errors: " + streamCount);
        System.out.println("Stream Time: " + streamTime + " ms");

        System.out.println("Loop Errors: " + loopCount);
        System.out.println("Loop Time: " + loopTime + " ms");

        System.out.println("Parallel Errors: " + parallelCount);
        System.out.println("Parallel Time: " + parallelTime + " ms");
    }
}
