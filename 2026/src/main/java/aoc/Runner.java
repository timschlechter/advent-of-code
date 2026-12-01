package aoc;

import java.util.ArrayList;
import java.util.List;

/**
 * Runs puzzle solutions.
 *   no args   : runs every DayNN class that exists
 *   "3"       : runs day 3
 *   "3 5 7"   : runs days 3, 5 and 7
 */
public final class Runner {

    public static void main(String[] args) {
        List<Integer> days = new ArrayList<>();
        for (String arg : args) days.add(Integer.parseInt(arg));
        if (days.isEmpty()) {
            for (int d = 1; d <= 25; d++) if (load(d) != null) days.add(d);
        }
        for (int d : days) run(d);
    }

    private static void run(int dayNumber) {
        Day day = load(dayNumber);
        if (day == null) {
            System.out.printf("Day %02d: no class aoc.days.Day%02d%n", dayNumber, dayNumber);
            return;
        }
        String input = Input.forDay(dayNumber);
        System.out.printf("Day %02d%n", dayNumber);
        timed("  part 1", () -> day.part1(input));
        timed("  part 2", () -> day.part2(input));
    }

    private static void timed(String label, java.util.function.Supplier<Object> part) {
        long start = System.nanoTime();
        Object result = part.get();
        long micros = (System.nanoTime() - start) / 1_000;
        System.out.printf("%s: %-20s (%,d us)%n", label, result, micros);
    }

    private static Day load(int day) {
        try {
            return (Day) Class.forName("aoc.days.Day%02d".formatted(day)).getDeclaredConstructor().newInstance();
        } catch (ClassNotFoundException e) {
            return null;
        } catch (ReflectiveOperationException e) {
            throw new RuntimeException(e);
        }
    }
}
