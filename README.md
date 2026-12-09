# Interview task

Each sample has a field holding a list of values, for example `List.of("PCR", "WGS")`.

Implement the method that checks whether a sample matches a filter:

```java
enum Operator { ALL, ANY, NONE, EXACTLY }

static boolean matches(List<String> sampleValues, Operator operator, List<String> filterValues)
```

| Operator | True if the sample has… |
|---|---|
| `ALL` | every filter value |
| `ANY` | at least one filter value |
| `NONE` | none of the filter values |
| `EXACTLY` | the same values as the filter, in any order |

Examples:

```java
matches(List.of("PCR", "WGS"), Operator.ALL,     List.of("PCR", "Sanger")); // false
matches(List.of("PCR", "WGS"), Operator.ANY,     List.of("Sanger", "WGS")); // true
matches(List.of("PCR", "WGS"), Operator.NONE,    List.of("Sanger"));        // true
matches(List.of("PCR", "WGS"), Operator.EXACTLY, List.of("WGS", "PCR"));    // true
```

## Where to write the code

The method and the tests for these examples are in `src/test/java/interview/MvtcFilterTest.java`.

## How to run

Requires JDK 17 or newer.

- **IntelliJ IDEA:** open the folder, let it import the Gradle project, then run `MvtcFilterTest`.
- **Command line:** `./gradlew test` (`gradlew.bat test` on Windows).
