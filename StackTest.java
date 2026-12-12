import org.junit.jupiter.api.Assertions;

import static org.junit.jupiter.api.Assertions.*;

class StackTest {

    @org.junit.jupiter.api.Test
    void push() {
        Stack stack = new Stack();
        stack.push(10);
        Assertions.assertFalse(stack.isEmpty());
        Assertions.assertEquals(10, stack.pop());
    }

    @org.junit.jupiter.api.Test
    void pop() {
        Stack stack = new Stack();
        stack.push(10);
        stack.push(20);
        Assertions.assertEquals(20, stack.pop());
        Assertions.assertEquals(10, stack.pop());
    }

    @org.junit.jupiter.api.Test
    void isEmpty() {
        Stack stack = new Stack();
        Assertions.assertTrue(stack.isEmpty());
        stack.push(10);
        Assertions.assertFalse(stack.isEmpty());
    }

    @org.junit.jupiter.api.Test
    void clear() {
        Stack stack = new Stack();
        stack.push(10);
        stack.clear();
        Assertions.assertTrue(stack.isEmpty());
    }
}
