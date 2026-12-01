package aoc;

import java.util.List;
import java.util.regex.Pattern;

/** Small parsing helpers that cover most AoC inputs. */
public final class Parse {
    private static final Pattern NUMBER = Pattern.compile("-?\\d+");

    private Parse() {}

    public static List<String> lines(String input) {
        return input.lines().toList();
    }

    /** Blocks separated by blank lines. */
    public static List<String> blocks(String input) {
        return List.of(input.split("\\R\\R"));
    }

    /** Every integer in the text, ignoring everything else. "x=3, y=-7" gives [3, -7]. */
    public static long[] longs(String text) {
        return NUMBER.matcher(text).results().mapToLong(m -> Long.parseLong(m.group())).toArray();
    }

    public static int[] ints(String text) {
        return NUMBER.matcher(text).results().mapToInt(m -> Integer.parseInt(m.group())).toArray();
    }

    public static char[][] grid(String input) {
        return input.lines().map(String::toCharArray).toArray(char[][]::new);
    }
}
