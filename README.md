## Here is a classic, production-support style coding challenge. It simulates parsing a raw log file stream to find a system bottleneck—a very common task in an incident management role.

Try to solve this without using an IDE or looking up syntax to match the test conditions.

---

### The Challenge: Log Analyzer

**Scenario:**

You are given a list of raw log strings. Each string follows the format:

`"TIMESTAMP | TRANSACTION_ID | STATUS | RESPONSE_TIME_MS"`

**Example Input:**

```java
List<String> rawLogs = Arrays.asList(
    "10:00:01 | TXN101 | SUCCESS | 150",
    "10:00:02 | TXN102 | ERROR | 450",
    "10:00:03 | TXN103 | SUCCESS | 600",
    "10:00:04 | TXN104 | ERROR | 200",
    "10:00:05 | TXN105 | SUCCESS | 800"
);

```

**Your Task:**

Write a Java method using **Java 8 Streams** (or standard Collections if you prefer) to filter out only the **`ERROR`** transactions where the response time is **greater than 300 ms**. The method should return a list of the matching `TRANSACTION_ID`s.

**Expected Output for the example above:**

`["TXN102"]` *(TXN104 is an error but under 300ms; TXN103 and TXN105 are slow but successful).*

---

### Method Signature to Fill:

```java
import java.util.*;
import java.util.stream.*;

public class LogAnalyzer {
    public static List<String> getSlowErrors(List<String> logs) {
        // Your code here
        
    }
}

```

> **Hint:** You will need to use `.split("\\s*\\|\\s*")` to break the string apart by the pipe character while ignoring whitespace.

Write out your solution below whenever you're ready! If you get stuck on the syntax or the string parsing, just let me know.

## Let's break this down into three clean steps.

First, we need to know how to split a single log line. If you take a line like `"10:00:02 | TXN102 | ERROR | 450"`, splitting it by the pipe character `|` gives you an array of 4 strings:

* `parts[0]` = Timestamp (`"10:00:02"`)
* `parts[1]` = Transaction ID (`"TXN102"`)
* `parts[2]` = Status (`"ERROR"`)
* `parts[3]` = Response Time (`"450"`)

---

### Step 1: The Base Filter Structure

We start with the stream of logs and add our first filter condition to check if the status column (`parts[2]`) equals `"ERROR"`.

```java
public static List<String> getSlowErrors(List<String> logs) {
    return logs.stream()
        .map(log -> log.split("\\s*\\|\\s*")) // Splits line into parts array
        .filter(parts -> parts[2].equals("ERROR")) // Keeps only errors
        // Next step goes here...
}

```

---

### Step 2: Adding the Numeric Condition

Now we need to check if the response time (`parts[3]`) is greater than 300. Because `parts[3]` is a String, we have to convert it to an integer using `Integer.parseInt()`.

How would you chain the next `.filter(...)` line right below the first one to handle this numeric check? Write out just that next line or give it a guess!

## Here is the final piece of the puzzle.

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

## To run and test this Java code inside your WSL (Windows Subsystem for Linux) environment using VS Code, you only need to create **two files** in your project folder.

Here is exactly what to create and how to set them up.

---

### 1. `LogAnalyzer.java`

This file contains the logic we just wrote. Create this file and paste the following code into it:

```java
import java.util.*;
import java.util.stream.*;

public class LogAnalyzer {
    public static List<String> getSlowErrors(List<String> logs) {
        return logs.stream()
            .map(log -> log.split("\\s*\\|\\s*")) 
            .filter(parts -> parts.length >= 4) // Safety check for bad log lines
            .filter(parts -> parts[2].equals("ERROR")) 
            .filter(parts -> Integer.parseInt(parts[3]) > 300) 
            .map(parts -> parts[1]) 
            .collect(Collectors.toList());
    }
}

```

### 2. `Main.java`

You need a execution point to feed data into your method and print the result. Create this second file in the same directory:

```java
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

```

---

### How to Run it in WSL Terminal

Open the built-in terminal in VS Code (`Ctrl + ~`) and execute these commands:

1. **Compile both files together:**
```bash
javac LogAnalyzer.java Main.java

```


2. **Run the program:**
```bash
java Main

```



You should instantly see the output printed in your terminal:
`Matching Transaction IDs: [TXN102]`
