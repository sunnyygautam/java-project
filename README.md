Here is the final piece of the puzzle.

We chain a second `.filter()` to parse the response time, and then we use `.map()` to grab just the Transaction ID (`parts[1]`) before collecting everything into a list.

Here is the complete solution:

```java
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

```

### Why this is perfect for a Production Support test:

1. **Clean Memory Management:** It processes the strings inline without creating heavy wrapper objects for every single log line.
2. **Robustness:** In a real exam, you might want to add a check to make sure `parts.length >= 4` before reading the indices, just in case a log line is corrupted or cut short.

Take a good look at the structure—especially how `Integer.parseInt()` is used inside the filter.

Do you feel comfortable with how this stream pipeline flows, or would you like to move on to a quick SQL query example since that's the next "Must Have" skill on the job description?
