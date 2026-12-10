import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
public class MySetTest {

    @Test
    public void testThatSetIsEmpty_WhenANewSetIsCreated() {
        MySet<String> set = new MySet<>();
        assertTrue(set.isEmpty());
    }

    @Test
    public void testThatSetIsNotEmpty_WhenAnElementIsAdded() {
        MySet<String> set = new MySet<>();
        set.add("Mercy");
        assertFalse(set.isEmpty());
    }

    @Test
    public void testThatSetSizeIncreases_WhenAnElementIsAdded() {
        MySet<String> set = new MySet<>();
        set.add("Mercy");
        assertEquals(1, set.size());
    }

    @Test
    public void testThatSetSizeDoesNotIncrease_WhenADuplicateElementIsAdded() {
        MySet<String> set = new MySet<>();
        set.add("Mercy");
        set.add("Mercy");
        assertEquals(1, set.size());
    }

    @Test
    public void testThatAddingAnExistingElementReturnsFalse_WhenTheElementAlreadyExists() {
        MySet<String> set = new MySet<>();
        set.add("Mercy");
        assertFalse(set.add("Mercy"));
    }

    @Test
    public void testThatAddingANewElementReturnsTrue_WhenTheElementDoesNotExist() {
        MySet<String> set = new MySet<>();
        assertTrue(set.add("Mercy"));
    }

    @Test
    public void testThatSetContainsAnElement_WhenTheElementExists() {
        MySet<String> set = new MySet<>();
        set.add("Mercy");
        assertTrue(set.contains("Mercy"));
    }

    @Test
    public void testThatSetDoesNotContainAnElement_WhenTheElementDoesNotExist() {
        MySet<String> set = new MySet<>();
        assertFalse(set.contains("Mercy"));
    }

    @Test
    public void testThatSetSizeDecreases_WhenAnExistingElementIsRemoved() {
        MySet<String> set = new MySet<>();
        set.add("Mercy");
        set.add("Folake");
        set.remove("Mercy");
        assertEquals(1, set.size());
    }

    @Test
    public void testThatSetNoLongerContainsAnElement_WhenTheElementIsRemoved() {
        MySet<String> set = new MySet<>();
        set.add("Mercy");
        set.remove("Mercy");
        assertFalse(set.contains("Mercy"));
    }

    @Test
    public void testThatSetSizeRemainsUnchanged_WhenANonExistingElementIsRemoved() {
        MySet<String> set = new MySet<>();
        set.add("Mercy");
        assertFalse(set.remove("Folake"));
        assertEquals(1, set.size());
    }

    @Test
    public void testThatSetIsEmpty_WhenAllElementsAreCleared() {
        MySet<String> set = new MySet<>();
        set.add("Mercy");
        set.add("Folake");
        set.clear();
        assertTrue(set.isEmpty());
        assertEquals(0, set.size());
    }
}