import java.util.*;
import java.util.stream.*;

public class LogAnalyzer {
    public static List<String> getSlowErrors(List<String> logs) {
        return logs.stream()
            // 1. Split each line into an array of strings
            .map(log -> log.split("\\s*\\|\\s*")) 
            
            // 2. Filter for status "ERROR"
            .filter(parts -> parts[2].equals("ERROR")) 
            
            // 3. Convert response time string to number and filter > 300
            .filter(parts -> Integer.parseInt(parts[3]) > 300) 
            
            // 4. Extract the Transaction ID
            .map(parts -> parts[1]) 
            
            // 5. Collect the results into a List
            .collect(Collectors.toList());
    }
}
