package aoc.days;

import aoc.Day;
import aoc.Parse;

import java.util.HashMap;
import java.util.Map;

/**
 * Template: copy this file to Day02.java etc. and replace the bodies.
 */
public class Day01 implements Day {

    @Override
    public Object part1(String input) {
        Map<Integer, Integer> counts = new HashMap<>();
        for (int i : Parse.ints(input)) {
            counts.merge(i, 1, Integer::sum);
        }

        return counts.entrySet().stream()
                .sorted(Map.Entry.<Integer, Integer>comparingByValue().reversed())
                .limit(3)
                .mapToInt(Map.Entry::getKey)
                .reduce(1, (a, b) -> a * b);
    }

    @Override
    public Object part2(String input) {
        Map<Integer, Integer> counts = new HashMap<>();
        for (int i : Parse.ints(input)) {
            counts.merge(i, 1, Integer::sum);
        }

        return counts.entrySet().stream()
                .sorted(Map.Entry.<Integer, Integer>comparingByValue())
                .limit(3)
                .mapToInt(Map.Entry::getKey)
                .reduce(1, (a, b) -> a * b);
    }
}
