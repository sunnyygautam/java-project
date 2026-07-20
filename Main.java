import java.util.*;

public class Main {
    public static void main(String[] args) {
        // Sample test data matching our scenario
        List<String> rawLogs = Arrays.asList(
            "10:00:01 | TXN101 | SUCCESS | 150",
            "10:00:02 | TXN102 | ERROR | 450",
            "10:00:03 | TXN103 | SUCCESS | 600",
            "10:00:04 | TXN104 | ERROR | 200",
            "10:00:05 | TXN105 | SUCCESS | 800"
        );

        // Call the method from LogAnalyzer
        List<String> result = LogAnalyzer.getSlowErrors(rawLogs);

        // Print the output to the console
        System.out.println("Matching Transaction IDs: " + result);
    }
}
