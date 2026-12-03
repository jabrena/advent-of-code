package info.jab.aoc2015.day15;

import com.google.common.base.Splitter;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;

class Day15Test {

    private static final Splitter INGREDIENT_SPLITTER = Splitter.on(": ");
    private static final Splitter PROPERTY_SPLITTER = Splitter.on(", ");
    private static final Splitter VALUE_SPLITTER = Splitter.on(' ');

    private Day15 solution;

    @BeforeEach
    void setUp() {
        solution = new Day15();
    }

    @SuppressWarnings("null")
    @Test
    void testPart1WithSampleData() {
        // Given the sample data from the problem description
        List<Ingredient> sampleIngredients = List.of(
            new Ingredient("Butterscotch", -1, -2, 6, 3, 8),
            new Ingredient("Cinnamon", 2, 3, -2, -1, 3)
        );

        // When calculating the max score for the sample
        long maxScore = findMaxScoreForIngredients(sampleIngredients, 100);

        // Then it should match the expected result from the problem
        assertThat(maxScore).isEqualTo(62842880L);
    }

    @Test
    void testPart1WithActualData() {
        // When solving part 1 with the actual input data
        long result = solution.getPart1Result("/day15/day15-input.txt");

        // Then it should give the correct answer
        assertThat(result).isEqualTo(222870L);
    }

    @Test
    void testScoreCalculationWithNegativeValues() {
        // Given ingredients that would produce negative property values
        List<Ingredient> ingredients = List.of(
            new Ingredient("Test1", -10, 1, 1, 1, 1),
            new Ingredient("Test2", 1, -10, 1, 1, 1)
        );

        // When calculating score with equal amounts
        long score = calculateScoreForAmounts(ingredients, new int[]{50, 50});

        // Then negative totals should become 0, making the total score 0
        assertThat(score).isZero();
    }

    @Test
    void testPart2WithSampleData() {
        // Given the sample data from the problem description
        List<Ingredient> sampleIngredients = List.of(
            new Ingredient("Butterscotch", -1, -2, 6, 3, 8),
            new Ingredient("Cinnamon", 2, 3, -2, -1, 3)
        );

        // When calculating the max score with calorie constraint for the sample
        long maxScore = findMaxScoreWithCaloriesForIngredients(sampleIngredients, 100, 500);

        // Then it should match the expected result from the problem (40 butterscotch, 60 cinnamon = 57600000)
        assertThat(maxScore).isEqualTo(57600000L);
    }

    @Test
    void testPart2WithActualData() {
        // When solving part 2 with the actual input data
        long result = solution.getPart2Result("/day15/day15-input.txt");

        // Then it should give the correct answer
        assertThat(result).isEqualTo(117936L);
    }

    @Test
    void testIngredientParsing() {
        // Given a sample ingredient line
        String line = "Sugar: capacity 3, durability 0, flavor 0, texture -3, calories 2";

        // When parsing the ingredient
        Ingredient ingredient = parseIngredientLine(line);

        // Then all properties should be correctly parsed
        assertThat(ingredient.name()).isEqualTo("Sugar");
        assertThat(ingredient.capacity()).isEqualTo(3);
        assertThat(ingredient.durability()).isZero();
        assertThat(ingredient.flavor()).isZero();
        assertThat(ingredient.texture()).isEqualTo(-3);
        assertThat(ingredient.calories()).isEqualTo(2);
    }

    // Helper methods to access private functionality for testing

    private long findMaxScoreForIngredients(List<Ingredient> ingredients, int totalTeaspoons) {
        return findMaxScoreRecursive(ingredients, totalTeaspoons, 0, new int[ingredients.size()]);
    }

    private long findMaxScoreWithCaloriesForIngredients(List<Ingredient> ingredients, int totalTeaspoons, int targetCalories) {
        return findMaxScoreWithCaloriesRecursive(ingredients, totalTeaspoons, targetCalories, 0, new int[ingredients.size()]);
    }

    private long findMaxScoreRecursive(List<Ingredient> ingredients, int remaining, int currentIndex, int[] amounts) {
        if (currentIndex == ingredients.size() - 1) {
            amounts[currentIndex] = remaining;
            return calculateScoreForAmounts(ingredients, amounts);
        }

        long maxScore = 0;
        for (int i = 0; i <= remaining; i++) {
            amounts[currentIndex] = i;
            long score = findMaxScoreRecursive(ingredients, remaining - i, currentIndex + 1, amounts);
            maxScore = Math.max(maxScore, score);
        }

        return maxScore;
    }

    private long findMaxScoreWithCaloriesRecursive(List<Ingredient> ingredients, int remaining, int targetCalories, int currentIndex, int[] amounts) {
        if (currentIndex == ingredients.size() - 1) {
            amounts[currentIndex] = remaining;
            if (calculateCaloriesForAmounts(ingredients, amounts) == targetCalories) {
                return calculateScoreForAmounts(ingredients, amounts);
            } else {
                return 0;
            }
        }

        long maxScore = 0;
        for (int i = 0; i <= remaining; i++) {
            amounts[currentIndex] = i;
            long score = findMaxScoreWithCaloriesRecursive(ingredients, remaining - i, targetCalories, currentIndex + 1, amounts);
            maxScore = Math.max(maxScore, score);
        }

        return maxScore;
    }

    private long calculateScoreForAmounts(List<Ingredient> ingredients, int[] amounts) {
        long capacity = 0, durability = 0, flavor = 0, texture = 0;

        for (int i = 0; i < ingredients.size(); i++) {
            Ingredient ingredient = ingredients.get(i);
            int amount = amounts[i];

            capacity += (long) ingredient.capacity() * amount;
            durability += (long) ingredient.durability() * amount;
            flavor += (long) ingredient.flavor() * amount;
            texture += (long) ingredient.texture() * amount;
        }

        // Negative totals become 0
        capacity = Math.max(0, capacity);
        durability = Math.max(0, durability);
        flavor = Math.max(0, flavor);
        texture = Math.max(0, texture);

        return capacity * durability * flavor * texture;
    }

    private int calculateCaloriesForAmounts(List<Ingredient> ingredients, int[] amounts) {
        int totalCalories = 0;

        for (int i = 0; i < ingredients.size(); i++) {
            Ingredient ingredient = ingredients.get(i);
            int amount = amounts[i];
            totalCalories += ingredient.calories() * amount;
        }

        return totalCalories;
    }

    private Ingredient parseIngredientLine(String line) {
        List<String> parts = INGREDIENT_SPLITTER.splitToList(line);
        String name = parts.get(0);
        List<String> properties = PROPERTY_SPLITTER.splitToList(parts.get(1));

        int capacity = Integer.parseInt(VALUE_SPLITTER.splitToList(properties.get(0)).get(1));
        int durability = Integer.parseInt(VALUE_SPLITTER.splitToList(properties.get(1)).get(1));
        int flavor = Integer.parseInt(VALUE_SPLITTER.splitToList(properties.get(2)).get(1));
        int texture = Integer.parseInt(VALUE_SPLITTER.splitToList(properties.get(3)).get(1));
        int calories = Integer.parseInt(VALUE_SPLITTER.splitToList(properties.get(4)).get(1));

        return new Ingredient(name, capacity, durability, flavor, texture, calories);
    }
}
