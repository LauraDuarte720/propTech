package co.edu.uniquindio.com.proptech.structures;

import co.edu.uniquindio.com.proptech.structures.linkedList.LinkedList;
import co.edu.uniquindio.com.proptech.structures.queue.Queue;
import co.edu.uniquindio.com.proptech.structures.stack.Stack;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class LinearStructuresTest {
    @Test
    void linkedListMaintainsOrderAcrossInsertionRemovalAndReverse() {
        LinkedList<Integer> list = new LinkedList<>();
        list.addLast(2);
        list.addFirst(1);
        list.addAt(2, 3);
        assertEquals(2, list.removeAt(1));
        list.reverse();
        assertEquals(List.of(3, 1), list.toJavaList());
        assertFalse(list.contains(2));
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(2));
    }

    @Test
    void queueIsFirstInFirstOutAndMergeDoesNotConsumeSource() {
        Queue<String> queue = new Queue<>();
        Queue<String> additional = new Queue<>();
        queue.enqueue("first");
        queue.enqueue("second");
        additional.enqueue("third");
        queue.merge(additional);
        assertEquals("first", queue.dequeue());
        assertEquals(List.of("second", "third"), queue.toJavaList());
        assertEquals(List.of("third"), additional.toJavaList());
        assertThrows(RuntimeException.class, () -> new Queue<>().dequeue());
    }

    @Test
    void boundedStackEnforcesCapacityAndPopsLastPushedValue() {
        Stack<Integer> stack = new Stack<>(2);
        stack.push(10);
        stack.push(20);
        assertTrue(stack.isFull());
        assertThrows(RuntimeException.class, () -> stack.push(30));
        assertEquals(20, stack.pop());
        assertEquals(10, stack.peek());
        assertThrows(RuntimeException.class, () -> new Stack<>().pop());
    }
}
