import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
public class MyStackTest {

    @Test
    public void testThatStackIsEmpty_WhenANewStackIsCreated() {
        MyStack stack = new MyStack();
        assertTrue(stack.isEmpty());
    }

    @Test
    public void testThatStackIsNotEmpty_WhenAnElementIsAdded() {
        MyStack stack = new MyStack();
        stack.push("milk");
        assertFalse(stack.isEmpty());
    }

    @Test
    public void testThatTheTopElementIsUpdated_WhenANewElementIsAdded() {
        MyStack stack = new MyStack();
        stack.push("milk");
        assertEquals("milk", stack.peek());
    }

    @Test
    public void testThatStackBecomesEmpty_WhenTheOnlyElementIsRemoved() {
        MyStack stack = new MyStack();
        stack.push("milk");
        String result = stack.pop();
        assertEquals("milk", result);
        assertTrue(stack.isEmpty());
    }

    @Test
    public void testThatPeekReturnsTheTopElement_WithoutRemovingIt() {
        MyStack stack = new MyStack();
        stack.push("milk");
        assertEquals("milk", stack.peek());
        assertFalse(stack.isEmpty());
    }

    @Test
    public void testThatStackIsFull_WhenMaximumCapacityIsReached() {
        MyStack stack = new MyStack(3);
        stack.push("milk");
        stack.push("bread");
        stack.push("butter");
        assertTrue(stack.isFull());
    }

    @Test
    public void testThatStackIsNotFull_WhenMaximumCapacityIsNotReached() {
        MyStack stack = new MyStack(3);
        stack.push("milk");
        assertFalse(stack.isFull());
    }

    @Test
    public void testThatStackFollowsLastInFirstOut_WhenMultipleElementsAreRemoved() {
        MyStack stack = new MyStack();
        stack.push("milk");
        stack.push("butter");
        assertEquals("butter", stack.pop());
        assertEquals("milk", stack.pop());
    }

    @Test
    public void testThatPeekReturnsTheLastAddedElement_WhenMultipleElementsAreAdded() {
        MyStack stack = new MyStack();
        stack.push("milk");
        stack.push("butter");
        assertEquals("butter", stack.peek());
    }

    @Test
    public void testThatStackSizeReflectsTheNumberOfElements_WhenMultipleElementsAreAdded() {
        MyStack stack = new MyStack();
        stack.push("milk");
        stack.push("butter");
        assertEquals(2, stack.size());
    }
}