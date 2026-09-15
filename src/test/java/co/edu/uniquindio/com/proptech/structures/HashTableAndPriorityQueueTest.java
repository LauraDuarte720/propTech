package co.edu.uniquindio.com.proptech.structures;

import co.edu.uniquindio.com.proptech.structures.hashTable.HashTable;
import co.edu.uniquindio.com.proptech.structures.priorityQueue.PriorityQueue;
import org.junit.jupiter.api.Test;

import java.util.Comparator;

import static org.junit.jupiter.api.Assertions.*;

class HashTableAndPriorityQueueTest {
    @Test
    void hashTableHandlesCollisionsUpdatesAndResize() {
        HashTable<CollisionKey, String> table = new HashTable<>(2);
        CollisionKey first = new CollisionKey("first");
        CollisionKey second = new CollisionKey("second");
        table.put(first, "one");
        table.put(second, "two");
        table.put(first, "updated");
        for (int i = 0; i < 10; i++) table.put(new CollisionKey("key-" + i), "value-" + i);

        assertEquals(12, table.size());
        assertEquals("updated", table.get(first));
        assertEquals("two", table.get(second));
        assertTrue(table.remove(second));
        assertFalse(table.containsKey(second));
    }

    @Test
    void priorityQueueReturnsElementsInComparatorOrderAndCanRemoveInteriorValue() {
        PriorityQueue<Integer> queue = new PriorityQueue<>(Comparator.<Integer>naturalOrder());
        queue.add(5);
        queue.add(1);
        queue.add(3);
        queue.add(2);
        assertEquals(1, queue.peek());
        assertTrue(queue.remove(3));
        assertFalse(queue.remove(9));
        assertEquals(1, queue.poll());
        assertEquals(2, queue.poll());
        assertEquals(5, queue.poll());
        assertTrue(queue.isEmpty());
        assertThrows(RuntimeException.class, queue::poll);
    }

    private record CollisionKey(String id) {
        @Override public int hashCode() { return 7; }
    }
}
