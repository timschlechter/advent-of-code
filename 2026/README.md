# Advent of Code 2026 (Java 25)

## Setup in IntelliJ
1. Unzip, then File > Open > select the `aoc2026` folder. Trust the project; IntelliJ imports it as Gradle.
2. If it complains about a missing JDK 25: File > Project Structure > SDKs > + > Download JDK > version 25 (e.g. Temurin or Corretto).
   Also set Settings > Build, Execution, Deployment > Build Tools > Gradle > Gradle JVM to that JDK.
3. Optional: in the Gradle tool window, run Tasks > build setup > wrapper, so `./gradlew` works from the terminal.

## Session cookie
Log in at adventofcode.com, open dev tools > Application/Storage > Cookies, copy the value of `session`,
and save it in a file `.aoc-session` in the project root (it's gitignored). Inputs are downloaded once and cached in `inputs/`.
Also replace YOUR_NAME / YOUR_EMAIL in `Input.java`; AoC asks automated tools to identify themselves.

## Daily loop
- Copy `days/Day01.java` to `DayNN.java`, paste the example into a test, make the test green.
- Run `Runner` with program argument `NN` (or no args to run all days). From a terminal: `./gradlew run --args="3"`.

## What's new since Java 14 (the useful bits for AoC)
| Feature | Since | Example |
|---|---|---|
| Records | 16 | `record Point(int x, int y) {}` gives equals/hashCode, perfect as map keys |
| Text blocks | 15 | `"""` multi-line strings, great for examples in tests |
| `Stream.toList()` | 16 | `lines.stream().map(...).toList()` |
| Pattern matching `instanceof` | 16 | `if (o instanceof Point p) p.x()` |
| Sealed interfaces | 17 | `sealed interface Op permits Add, Mul {}` |
| Switch patterns + record deconstruction | 21 | `switch (op) { case Add(var a, var b) -> a + b; ... }` |
| Sequenced collections | 21 | `list.getFirst()`, `list.getLast()`, `list.reversed()` |
| Virtual threads | 21 | rarely needed for AoC, but there |
| Unnamed variables `_` | 22 | `catch (Exception _)`, `case Add(var a, _)` |
| Stream gatherers | 24 | `stream.gather(Gatherers.windowSliding(3))` for sliding windows |
| Compact source files, `IO.println` | 25 | a single file with just `void main() { IO.println("hi"); }` runs |
| Module imports | 25 | `import module java.base;` imports all of java.util, java.io, etc. |
