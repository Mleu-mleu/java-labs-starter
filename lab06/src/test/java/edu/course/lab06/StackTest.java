package edu.course.lab06;

import org.junit.jupiter.api.Test;
import java.util.NoSuchElementException;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class StackTest {

    @Test
    void shouldHandleEmptyStackCorrectly() {
        Stack<String> stack = new Stack<>();
        assertTrue(stack.isEmpty());
        assertEquals(0, stack.size());
        assertThrows(NoSuchElementException.class, stack::pop);
        assertThrows(NoSuchElementException.class, stack::peek);
    }

    @Test
    void shouldPushPeekAndPopStrings() {
        Stack<String> stack = new Stack<>();
        stack.push("Первый");
        stack.push("Второй");
        assertFalse(stack.isEmpty());
        assertEquals(2, stack.size());
        assertEquals("Второй", stack.peek());
        assertEquals(2, stack.size()); // peek не удаляет элемент
        assertEquals("Второй", stack.pop());
        assertEquals(1, stack.size());
        assertEquals("Первый", stack.pop());
        assertTrue(stack.isEmpty());
    }

    @Test
    void shouldWorkWithIntegersAndRejectNull() {
        Stack<Integer> intStack = new Stack<>();
        intStack.push(10);
        intStack.push(20);
        assertEquals(20, intStack.pop());
        assertEquals(10, intStack.peek());
        assertThrows(NullPointerException.class, () -> intStack.push(null));
    }
}

