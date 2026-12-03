package info.jab.aoc2022.day9;

record Movement(Direction direction, Integer number) {
    public static Movement fromString(String str) {
        int separatorIndex = str.indexOf(' ');
        return new Movement(Direction.fromValue(str.substring(0, separatorIndex)),
                Integer.parseInt(str.substring(separatorIndex + 1)));
    }
}
