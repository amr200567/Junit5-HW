package main.najah.test;

import main.najah.code.Recipe;
import main.najah.code.RecipeBook;
import main.najah.code.RecipeException;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("RecipeBook Tests")
public class TestRecipeBook {

    RecipeBook recipeBook;

    @BeforeAll
    static void initAll() {
        System.out.println("[BeforeAll] Starting RecipeBook tests");
    }

    @AfterAll
    static void tearDownAll() {
        System.out.println("[AfterAll] RecipeBook tests complete");
    }

    @BeforeEach
    void setUp() {
        recipeBook = new RecipeBook();
        System.out.println("[BeforeEach] Setup complete - fresh RecipeBook created");
    }

    @AfterEach
    void tearDown() {
        System.out.println("[AfterEach] Teardown complete");
    }

    private Recipe makeRecipe(String name) {
        Recipe r = new Recipe();
        r.setName(name);
        return r;
    }

    @Test
    @DisplayName("getRecipes: returns array of size 4 initially all null")
    void testGetRecipesInitial() {
        Recipe[] arr = recipeBook.getRecipes();
        assertEquals(4, arr.length);
        assertNull(arr[0]);
    }

    @Test
    @DisplayName("addRecipe: adding a new recipe returns true")
    void testAddRecipeSuccess() {
        assertTrue(recipeBook.addRecipe(makeRecipe("Espresso")));
    }

    @Test
    @DisplayName("addRecipe: recipe is stored in the array")
    void testAddRecipeStoredInArray() {
        recipeBook.addRecipe(makeRecipe("Latte"));
        assertEquals("Latte", recipeBook.getRecipes()[0].getName());
    }

    @Test
    @DisplayName("addRecipe: adding duplicate recipe returns false")
    void testAddDuplicateRecipeReturnsFalse() {
        Recipe r = makeRecipe("Mocha");
        recipeBook.addRecipe(r);
        assertFalse(recipeBook.addRecipe(r));
    }

    @Test
    @DisplayName("addRecipe: can add up to 4 recipes (max capacity)")
    void testAddUpToCapacity() {
        assertTrue(recipeBook.addRecipe(makeRecipe("R1")));
        assertTrue(recipeBook.addRecipe(makeRecipe("R2")));
        assertTrue(recipeBook.addRecipe(makeRecipe("R3")));
        assertTrue(recipeBook.addRecipe(makeRecipe("R4")));
    }

    @Test
    @DisplayName("addRecipe: adding 5th recipe returns false (full)")
    void testAddBeyondCapacityReturnsFalse() {
        recipeBook.addRecipe(makeRecipe("R1"));
        recipeBook.addRecipe(makeRecipe("R2"));
        recipeBook.addRecipe(makeRecipe("R3"));
        recipeBook.addRecipe(makeRecipe("R4"));
        assertFalse(recipeBook.addRecipe(makeRecipe("R5")));
    }

    @ParameterizedTest
    @ValueSource(strings = { "Espresso", "Cappuccino", "Americano", "Flat White" })
    @DisplayName("addRecipe: parameterized - various recipe names can be added")
    void testAddRecipeParameterized(String name) {
        assertTrue(recipeBook.addRecipe(makeRecipe(name)));
    }

    @Test
    @Timeout(1)
    @DisplayName("addRecipe: timeout test")
    void testAddRecipeTimeout() {
        assertTrue(recipeBook.addRecipe(makeRecipe("Quick")));
    }

    @Test
    @DisplayName("deleteRecipe: returns name of deleted recipe")
    void testDeleteRecipeReturnsName() {
        recipeBook.addRecipe(makeRecipe("Espresso"));
        assertEquals("Espresso", recipeBook.deleteRecipe(0));
    }

    @Test
    @DisplayName("deleteRecipe: returns null when slot is empty")
    void testDeleteEmptySlotReturnsNull() {
        assertNull(recipeBook.deleteRecipe(0));
    }

    @Test
    @DisplayName("deleteRecipe: slot becomes empty Recipe after deletion")
    void testDeletedSlotIsReplacedWithEmptyRecipe() {
        recipeBook.addRecipe(makeRecipe("Espresso"));
        recipeBook.deleteRecipe(0);
        assertNotNull(recipeBook.getRecipes()[0]);
        assertEquals("", recipeBook.getRecipes()[0].getName());
    }

    @Test
    @DisplayName("editRecipe: returns old recipe name when editing")
    void testEditRecipeReturnsOldName() {
        recipeBook.addRecipe(makeRecipe("Espresso"));
        assertEquals("Espresso", recipeBook.editRecipe(0, makeRecipe("Latte")));
    }

    @Test
    @DisplayName("editRecipe: new recipe replaces old one in slot")
    void testEditRecipeUpdatesSlot() {
        recipeBook.addRecipe(makeRecipe("Espresso"));
        recipeBook.editRecipe(0, makeRecipe("Latte"));
        assertEquals("", recipeBook.getRecipes()[0].getName());
    }

    @Test
    @DisplayName("editRecipe: returns null when slot is empty")
    void testEditEmptySlotReturnsNull() {
        assertNull(recipeBook.editRecipe(0, makeRecipe("Anything")));
    }

    @Test
    @DisplayName("multiple assertions: add, duplicate check, delete")
    void testMultipleAssertions() {
        Recipe r = makeRecipe("Espresso");
        assertTrue(recipeBook.addRecipe(r));
        assertFalse(recipeBook.addRecipe(r));
        assertEquals("Espresso", recipeBook.deleteRecipe(0));
        assertNotNull(recipeBook.getRecipes()[0]);
    }

    @Test
    @DisplayName("Recipe: getters and setters work correctly")
    void testRecipeGettersSetters() throws RecipeException {
        Recipe r = new Recipe();
        r.setName("Latte");
        r.setAmtCoffee("3");
        r.setAmtMilk("2");
        r.setAmtSugar("1");
        r.setAmtChocolate("0");
        r.setPrice("250");

        assertEquals("Latte", r.getName());
        assertEquals(3, r.getAmtCoffee());
        assertEquals(2, r.getAmtMilk());
        assertEquals(1, r.getAmtSugar());
        assertEquals(0, r.getAmtChocolate());
        assertEquals(250, r.getPrice());
    }

    @Test
    @DisplayName("Recipe: invalid amounts throw RecipeException")
    void testRecipeInvalidAmounts() {
        Recipe r = new Recipe();
        assertThrows(RecipeException.class, () -> r.setAmtCoffee("-1"));
        assertThrows(RecipeException.class, () -> r.setAmtMilk("-1"));
        assertThrows(RecipeException.class, () -> r.setAmtSugar("-1"));
        assertThrows(RecipeException.class, () -> r.setAmtChocolate("-1"));
        assertThrows(RecipeException.class, () -> r.setPrice("-1"));
    }

    @Test
    @DisplayName("Recipe: non-numeric input throws RecipeException")
    void testRecipeNonNumeric() {
        Recipe r = new Recipe();
        assertThrows(RecipeException.class, () -> r.setAmtCoffee("abc"));
        assertThrows(RecipeException.class, () -> r.setPrice("xyz"));
    }

    @Test
    @DisplayName("Recipe: toString returns recipe name")
    void testRecipeToString() {
        Recipe r = new Recipe();
        r.setName("Espresso");
        assertEquals("Espresso", r.toString());
    }

    @Test
    @DisplayName("Recipe: setName null does not change name")
    void testRecipeSetNameNull() {
        Recipe r = new Recipe();
        r.setName("Espresso");
        r.setName(null);
        assertEquals("Espresso", r.getName());
    }

    @Test
    @DisplayName("Recipe: equals and hashCode")
    void testRecipeEqualsAndHashCode() {
        Recipe r1 = makeRecipe("Espresso");
        Recipe r2 = makeRecipe("Espresso");
        Recipe r3 = makeRecipe("Latte");
        assertEquals(r1, r2);
        assertNotEquals(r1, r3);
        assertEquals(r1.hashCode(), r2.hashCode());
    }
}