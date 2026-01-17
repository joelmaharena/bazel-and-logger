import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Stream;

public class Application {
    private final Logger logger;
    private final Map<String, AtomicInteger> metrics = new ConcurrentHashMap<>();

    // Constructor Injection
    public Application(Logger logger) {
        this.logger = logger;
        metrics.put("errors_total", new AtomicInteger(0));
    }

    public void doWork() {
        logger.log("Analyzing log file...");

        Path logPath = Path.of("build_logs.txt");

            try (Stream<String> lines = Files.lines(logPath)) {
                lines.filter(line -> line.contains("ERROR"))
                        .forEach(line -> {
                            logger.log("FOUND ERROR: " + line);
                            metrics.get("errors_total").incrementAndGet();
                        });
            } catch (IOException e) {
                logger.log("CRITICAL: Could not read log file: " + e.getMessage());
            }
        }

    public void startService() {
        logger.log("Service started. Monitoring for build errors...");
        while (true) { 
            try {
               doWork();

               printMetrics();

               Thread.sleep(10000); 
            } catch (InterruptedException e) {
                logger.log("Service stopping...");
                break;
            }
        }
    }
    public void printMetrics() {
        System.out.println("\n--- METRICS REPORT ---");
        metrics.forEach((key, value) -> {
            System.out.println(key + ": " + value.get());
        });
        System.out.println("----------------------\n");
    }
    public static void main(String[] args) {
        Logger myLogger = new ConsoleLogger();
        Application app = new Application(myLogger);
        app.startService();
    }
}