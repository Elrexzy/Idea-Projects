import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LinkedListTest {

    LinkedList myLinkedList;

    @BeforeEach
    public void setup() {
        myLinkedList = new LinkedList();
    }

    @Test
    public void testThatLinkedListIsEmpty() {
        assertTrue(myLinkedList.isEmpty());
    }

    @Test
    public void testThatICanAddElementToLinkedList() {
        myLinkedList.add("Fatima");

        assertEquals(1, myLinkedList.size());
    }

    @Test
    public void testThatICanAddTwoElementsToLinkedList() {
        myLinkedList.add("Fatima");
        myLinkedList.add("Yusuf");

        assertEquals(2, myLinkedList.size());
    }

    @Test
    public void testThatICanGetElementFromLinkedList() {
        myLinkedList.add("Fatima");

        assertEquals("Fatima", myLinkedList.get(0));
    }

    @Test
    public void testThatICanGetTwoElementsFromLinkedList() {
        myLinkedList.add("Fatima");
        myLinkedList.add("Yusuf");

        assertEquals("Fatima", myLinkedList.get(0));
        assertEquals("Yusuf", myLinkedList.get(1));
    }

    @Test
    public void testThatYouCannotGetElementFromUnknownIndex() {
        try {
            myLinkedList.get(0);
            fail("Expected IllegalStateException was not thrown");

        } catch (IllegalStateException Yusuf) {
            assertEquals("Index Doesn't Exist",Yusuf.getMessage());
        }
    }

    @Test
    public void testThatICanRemoveElementFromLinkedList() {
        myLinkedList.add("Fatima");

        myLinkedList.remove("Fatima");

        assertEquals(0, myLinkedList.size());
    }

    @Test
    public void testThatLinkedListBecomesEmptyAfterRemovingAllElements() {
        myLinkedList.add("Fatima");
        myLinkedList.add("Yusuf");

        myLinkedList.remove("Fatima");
        myLinkedList.remove("Yusuf");

        assertTrue(myLinkedList.isEmpty());
    }

    @Test
    public void testThatICanCheckIfLinkedListContainsElement() {
        myLinkedList.add("Fatima");

        assertTrue(myLinkedList.contains("Fatima"));
    }

    @Test
    public void testThatLinkedListDoesNotContainUnknownElement() {
        assertFalse(myLinkedList.contains("Fatima"));
    }

    @Test
    public void testThatYouCannotRemoveUnknownElement() {
        try {
            myLinkedList.remove("Fatima");
            fail("Expected IllegalStateException was not thrown");

        } catch (IllegalStateException Yusuf) {
            assertEquals("LinkedList Is Empty", Yusuf.getMessage());
        }
    }
}