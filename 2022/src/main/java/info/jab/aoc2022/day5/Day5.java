package info.jab.aoc2022.day5;

import com.putoet.resources.ResourceLines;
import info.jab.aoc.Day;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.regex.Pattern;
import java.util.stream.IntStream;
import java.util.StringTokenizer;

/**
 * Solution for AOC 2022, Day 5
 * https://adventofcode.com/2022/day/5
 *
 */
public class Day5 implements Day<String> {

    private static final Pattern LINE_SEPARATOR_PATTERN = Pattern.compile("\n");

    // @formatter:off
    private record Command(Integer quantity, Integer from, Integer to) {
        private static Command fromString(String str) {
            var tokens = new StringTokenizer(str);
            tokens.nextToken();
            int quantity = Integer.parseInt(tokens.nextToken());
            tokens.nextToken();
            int from = Integer.parseInt(tokens.nextToken()) - 1;
            tokens.nextToken();
            int to = Integer.parseInt(tokens.nextToken()) - 1;
            return new Command(
                    quantity,
                    from,
                    to);
        }
    }

    private Function<String, List<Command>> recreateCommands = param -> Arrays
        .stream(LINE_SEPARATOR_PATTERN.split(param))
        .map(Command::fromString)
        .toList();
    // @formatter:on

    private static final Pattern GROUPS_PATTERN = Pattern.compile("(?<=\\G.{4})");
    private static final Pattern OPEN_PATTERN = Pattern.compile("\\[");
    private static final Predicate<String> OPEN_PATTERN_FILTER = OPEN_PATTERN.asPredicate();
    private static final Pattern CLOSE_PATTERN = Pattern.compile("]");

    private Function<String, List<Deque<String>>> recreateStacks = param -> {
        //Create LIFO Queue
        var numberOfStacks = Arrays
            .stream(LINE_SEPARATOR_PATTERN.split(param))
            .filter(Predicate.not(OPEN_PATTERN_FILTER))
            .map(str -> str.substring(str.length() - 1))
            .map(Integer::valueOf)
            .findFirst()
            .orElseThrow();

        List<Deque<String>> stacks = new ArrayList<>();
        for (int i = 0; i < numberOfStacks; i++) {
            stacks.add(new ArrayDeque<>());
        }

        //Populate LIFO Queue
        Arrays
            .stream(LINE_SEPARATOR_PATTERN.split(param))
            .filter(OPEN_PATTERN_FILTER)
            .forEach(str -> {
                String[] groups = GROUPS_PATTERN.split(str);
                //Streams doesn´t offer the index
                AtomicInteger counter = new AtomicInteger(0);
                Arrays
                    .stream(groups)
                    .forEach(part -> {
                        if (OPEN_PATTERN.matcher(part).find()) {
                            stacks.get(counter.get()).add(part);
                        }
                        counter.incrementAndGet();
                    });
            });

        return stacks;
    };

    private Function<List<Deque<String>>, String> getResult = param ->
        param
            .stream()
            .map(lifo -> {
                //Mutable String
                var tempValue = lifo.pollFirst();
                tempValue = CLOSE_PATTERN.matcher(tempValue).replaceAll("");
                tempValue = OPEN_PATTERN.matcher(tempValue).replaceAll("");
                return tempValue.trim();
            })
            .reduce("", String::concat);

    private record Tuple(List<Deque<String>> stacks, List<Command> commands) {}

    private Function<String, Tuple> recreateStateFromFile = fileName -> {
        var fileLoaded = String.join("\n", ResourceLines.list("/" + fileName));
        int separatorIndex = fileLoaded.indexOf("\n\n");
        var stacksPart = fileLoaded.substring(0, separatorIndex);
        var commandsPart = fileLoaded.substring(separatorIndex + 2);

        var stacks = recreateStacks.apply(stacksPart);
        var commands = recreateCommands.apply(commandsPart);

        return new Tuple(stacks, commands);
    };

    @Override
    public String getPart1Result(String fileName) {
        Tuple state = recreateStateFromFile.apply(fileName);

        //Apply commands over the stacks
        state
            .commands()
            .forEach(command ->
                IntStream
                    .rangeClosed(1, command.quantity())
                    .forEach(i -> {
                        String element = state.stacks().get(command.from()).pollFirst();
                        state.stacks().get(command.to()).addFirst(element);
                    })
            );

        return getResult.apply(state.stacks());
    }

    @Override
    public String getPart2Result(String fileName) {
        Tuple state = recreateStateFromFile.apply(fileName);

        //Apply commands over the stacks
        state
            .commands()
            .forEach(command -> {
                var elementList = IntStream
                    .rangeClosed(1, command.quantity())
                    .mapToObj(i -> state.stacks().get(command.from()).pollFirst())
                    .toList();

                //Streams doesn´t offer the index
                for (int i = elementList.size(); i-- > 0;) {
                    state.stacks().get(command.to).addFirst(elementList.get(i));
                }
            });

        return getResult.apply(state.stacks());
    }
}
