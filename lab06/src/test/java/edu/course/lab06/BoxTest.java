package edu.course.lab06;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class BoxTest {

    @Test
    void shouldStoreAndUpdateString() {
        Box<String> stringBox = new Box<>("значение класса Box");
        assertEquals("значение класса Box", stringBox.get());
        stringBox.set("2е значение класса Box");
        assertEquals("2е значение класса Box", stringBox.get());

    }

    @Test
    void shouldStoreAndUpdateInteger() {
        Box<Integer> intBox = new Box<>(42);
        assertEquals(42, intBox.get());
        intBox.set(100);
        assertEquals(100, intBox.get());
    }

    @Test
    void shouldAllowNullValue() {
        Box<String> emptyBox = new Box<>(null);
        assertNull(emptyBox.get());
    }
}
