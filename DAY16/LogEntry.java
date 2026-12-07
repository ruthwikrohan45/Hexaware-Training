import java.time.LocalDateTime;

public record LogEntry(
    LocalDateTime timestamp,
    String level,
    String service,
    int statusCode,
    long responseTime,
    String message
) {
}
