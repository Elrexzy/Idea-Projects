import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MyQueueTest {

    @Test
    public void testThatQueueIsEmpty_WhenANewQueueIsCreated() {
        MyQueue myqueue = new MyQueue();
        assertTrue(myqueue.isEmpty());
    }

    @Test
    public void testThatQueueIsNotEmpty_WhenAnElementIsAdded() {
        MyQueue myqueue = new MyQueue();
        myqueue.enqueue("Mercy");
        assertFalse(myqueue.isEmpty());
    }

    @Test
    public void testThatQueueSizeIncreases_WhenAnElementIsAdded() {
        MyQueue myqueue = new MyQueue();
        myqueue.enqueue("Mercy");
        assertEquals(1, myqueue.size());
    }

    @Test
    public void testThatDequeueReturnsTheFirstAddedElement_WhenMultipleElementsAreAdded() {
        MyQueue myqueue = new MyQueue();
        myqueue.enqueue("Mercy");
        myqueue.enqueue("Folake");
        assertEquals("Mercy", myqueue.dequeue());
    }

    @Test
    public void testThatPeekReturnsTheFirstElement_WithoutRemovingIt() {
        MyQueue myqueue = new MyQueue();
        myqueue.enqueue("Mercy");
        assertEquals("Mercy", myqueue.peek());
        assertEquals(1, myqueue.size());
    }

    @Test
    public void testThatQueueSizeReflectsTheNumberOfElements_WhenMultipleElementsAreAdded() {
        MyQueue myqueue = new MyQueue();
        myqueue.enqueue("Mercy");
        myqueue.enqueue("Folake");
        myqueue.enqueue("Tinubu");
        assertEquals(3, myqueue.size());
    }

    @Test
    public void testThatDequeueThrowsAnException_WhenQueueIsEmpty() {
        MyQueue myqueue = new MyQueue();
        assertThrows(RuntimeException.class, () -> myqueue.dequeue());
    }

    @Test
    public void testThatPeekThrowsAnException_WhenQueueIsEmpty() {
        MyQueue myqueue = new MyQueue();
        assertThrows(RuntimeException.class, () -> myqueue.peek());
    }
}