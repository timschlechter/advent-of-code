package aoc;

/** Implement one of these per puzzle day, named aoc.days.DayNN. */
public interface Day {
    Object part1(String input);

    default Object part2(String input) {
        return "not solved yet";
    }
}
