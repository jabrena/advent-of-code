package info.jab.aoc2022.day7;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

/**
 * Recreate the FileSystem using a HashMap
 *
 * In order to have "Memory with the path" the solution use the help of a Stack (LIFO)
 * https://docs.oracle.com/javase/7/docs/api/java/util/Stack.html
 *
 */
class FileSystemRecreation {
    private FileSystemRecreation() {
        // Utility class - prevent instantiation
    }

    public static final Function<List<String>, Map<String, Long>> from = data -> {
        Map<String, Long> fsAsMap = new HashMap<>();
        var paths = new ArrayDeque<String>();
        for (var line : data) {
            //Case: Empty
            if (line.isEmpty()) {
                // Skip empty lines
            } else if (line.startsWith("$ cd")) {
                //Case $ cd
                if (line.equals("$ cd ..")) {
                    paths.removeLast();
                } else {
                    var dirName = line.substring(5);
                    paths.addLast(paths.isEmpty() ? dirName : paths.peekLast() + dirName + "/");
                }
            } else if (!line.equals("$ ls") && !line.startsWith("dir")) {
                //Case: file (not $ ls and not dir)
                long weight = Long.parseLong(line.substring(0, line.indexOf(' ')));
                paths.forEach(p -> fsAsMap.put(p, fsAsMap.getOrDefault(p, 0L) + weight));
            }
        }

        return fsAsMap;
    };
}
