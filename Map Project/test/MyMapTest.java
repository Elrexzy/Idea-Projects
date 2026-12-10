import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
public class MyMapTest {

    @Test
    public void testThatMapIsEmpty_WhenANewMapIsCreated() {
        MyMap<String, Integer> map = new MyMap<>();
        assertTrue(map.isEmpty());
    }

    @Test
    public void testThatMapIsNotEmpty_WhenAnEntryIsAdded() {
        MyMap<String, Integer> map = new MyMap<>();
        map.put("Mercy", 20);
        assertFalse(map.isEmpty());
    }

    @Test
    public void testThatMapSizeIncreases_WhenAnEntryIsAdded() {
        MyMap<String, Integer> map = new MyMap<>();
        map.put("Mercy", 20);
        assertEquals(1, map.size());
    }

    @Test
    public void testThatMapSizeIncreases_WhenMultipleEntriesAreAdded() {
        MyMap<String, Integer> map = new MyMap<>();
        map.put("Mercy", 20);
        map.put("Folake", 25);
        map.put("Elrexzy", 22);
        assertEquals(3, map.size());
    }

    @Test
    public void testThatMapReturnsTheCorrectValue_WhenAnExistingKeyIsRetrieved() {
        MyMap<String, Integer> map = new MyMap<>();
        map.put("Mercy", 20);
        assertEquals(20, map.get("Mercy"));
    }

    @Test
    public void testThatMapReturnsNull_WhenANonExistingKeyIsRetrieved() {
        MyMap<String, Integer> map = new MyMap<>();
        assertNull(map.get("Mercy"));
    }

    @Test
    public void testThatMapUpdatesTheValue_WhenAnExistingKeyIsAddedAgain() {
        MyMap<String, Integer> map = new MyMap<>();
        map.put("Mercy", 20);
        map.put("Mercy", 25);
        assertEquals(25, map.get("Mercy"));
    }

    @Test
    public void testThatMapSizeDoesNotIncrease_WhenAnExistingKeyIsAddedAgain() {
        MyMap<String, Integer> map = new MyMap<>();
        map.put("Mercy", 20);
        map.put("Mercy", 25);
        assertEquals(1, map.size());
    }

    @Test
    public void testThatMapContainsAKey_WhenTheKeyExists() {
        MyMap<String, Integer> map = new MyMap<>();
        map.put("Mercy", 20);
        assertTrue(map.containsKey("Mercy"));
    }

    @Test
    public void testThatMapDoesNotContainAKey_WhenTheKeyDoesNotExist() {
        MyMap<String, Integer> map = new MyMap<>();
        assertFalse(map.containsKey("Mercy"));
    }

    @Test
    public void testThatMapSizeDecreases_WhenAnExistingKeyIsRemoved() {
        MyMap<String, Integer> map = new MyMap<>();
        map.put("Mercy", 20);
        map.put("Folake", 25);
        map.remove("Mercy");
        assertEquals(1, map.size());
    }

    @Test
    public void testThatMapReturnsTheRemovedValue_WhenAnExistingKeyIsRemoved() {
        MyMap<String, Integer> map = new MyMap<>();
        map.put("Mercy", 20);
        assertEquals(20, map.remove("Mercy"));
    }

    @Test
    public void testThatMapSizeRemainsUnchanged_WhenANonExistingKeyIsRemoved() {
        MyMap<String, Integer> map = new MyMap<>();
        map.put("Mercy", 20);
        assertNull(map.remove("Folake"));
        assertEquals(1, map.size());
    }

    @Test
    public void testThatMapIsEmpty_WhenAllEntriesAreCleared() {
        MyMap<String, Integer> map = new MyMap<>();
        map.put("Mercy", 20);
        map.put("Folake", 25);
        map.clear();
        assertTrue(map.isEmpty());
        assertEquals(0, map.size());
    }
}