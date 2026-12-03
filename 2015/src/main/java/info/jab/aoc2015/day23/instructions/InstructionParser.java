package info.jab.aoc2015.day23.instructions;

import com.google.common.base.Splitter;
import java.util.List;
import java.util.regex.Pattern;

public class InstructionParser {

    private static final Splitter INSTRUCTION_SPLITTER = Splitter.on(Pattern.compile("[, ]+"));
    
    private InstructionParser() {
        // Utility class - prevent instantiation
    }
    public static List<Instruction> parse(List<String> lines) {
        return lines.stream()
            .map(InstructionParser::parseInstruction)
            .toList();
    }

    private static Instruction parseInstruction(String line) {
        List<String> parts = INSTRUCTION_SPLITTER.splitToList(line);
        String cmd = parts.get(0);
        
        return switch (cmd) {
            case "hlf" -> new Hlf(parts.get(1));
            case "tpl" -> new Tpl(parts.get(1));
            case "inc" -> new Inc(parts.get(1));
            case "jmp" -> new Jmp(Integer.parseInt(parts.get(1)));
            case "jie" -> new Jie(parts.get(1), Integer.parseInt(parts.get(2)));
            case "jio" -> new Jio(parts.get(1), Integer.parseInt(parts.get(2)));
            default -> throw new IllegalArgumentException("Unknown instruction: " + cmd);
        };
    }
}

