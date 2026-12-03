package info.jab.aoc2015.day7;

import com.google.common.base.Splitter;
import java.util.List;

public record Instruction(String input1, String operation, String input2, String output) {
    
    private static final String LSHIFT_OPERATION = "LSHIFT";
    private static final String RSHIFT_OPERATION = "RSHIFT";
    private static final String ARROW_SEPARATOR = "->";
    private static final Splitter ARROW_SPLITTER = Splitter.on(ARROW_SEPARATOR);

    public static Instruction parse(String raw) {
        if (raw == null || !raw.contains(ARROW_SEPARATOR)) {
            throw new IllegalArgumentException("Invalid instruction: " + raw);
        }
        
        List<String> splitArrow = ARROW_SPLITTER.splitToList(raw);
        if (splitArrow.size() != 2) {
            throw new IllegalArgumentException("Invalid instruction: " + raw);
        }
        
        String output = splitArrow.get(1).trim();
        String input = splitArrow.get(0).trim();
        
        String input1 = null;
        String operation = null;
        String input2 = null;
        
        if (input.startsWith("NOT")) {
            input1 = input.substring(4).trim();
            operation = "NOT";
        } else if (input.contains("AND")) {
            List<String> ops = Splitter.on("AND").splitToList(input);
            input1 = ops.get(0).trim();
            operation = "AND";
            input2 = ops.get(1).trim();
        } else if (input.contains("OR")) {
            List<String> ops = Splitter.on("OR").splitToList(input);
            input1 = ops.get(0).trim();
            operation = "OR";
            input2 = ops.get(1).trim();
        } else if (input.contains(LSHIFT_OPERATION)) {
            List<String> ops = Splitter.on(LSHIFT_OPERATION).splitToList(input);
            input1 = ops.get(0).trim();
            operation = LSHIFT_OPERATION;
            input2 = ops.get(1).trim();
        } else if (input.contains(RSHIFT_OPERATION)) {
            List<String> ops = Splitter.on(RSHIFT_OPERATION).splitToList(input);
            input1 = ops.get(0).trim();
            operation = RSHIFT_OPERATION;
            input2 = ops.get(1).trim();
        } else {
            input1 = input;
            operation = "->";
        }
        
        return new Instruction(input1, operation, input2, output);
    }
}
