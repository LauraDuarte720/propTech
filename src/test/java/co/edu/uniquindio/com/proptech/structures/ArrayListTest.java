package co.edu.uniquindio.com.proptech.structures;

import co.edu.uniquindio.com.proptech.structures.arrayList.ArrayList;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ArrayListTest {
    @Test
    void supportsInsertionReplacementAndRemovalWithoutLosingOrder() {
        ArrayList<String> list = new ArrayList<>(2);
        list.add("alpha");
        list.add("gamma");
        list.add(1, "beta");

        assertEquals(3, list.size());
        assertEquals("beta", list.set(1, "bravo"));
        assertArrayEquals(new Object[]{"alpha", "bravo", "gamma"}, list.toArray());
        assertEquals("bravo", list.remove(1));
        assertArrayEquals(new Object[]{"alpha", "gamma"}, list.toArray());
    }

    @Test
    void supportsHigherLevelOperationsAndValidatesIndexes() {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(3);
        list.add(1);
        list.add(2);

        list.sort();
        assertArrayEquals(new Object[]{1, 2, 3}, list.toArray());
        assertArrayEquals(new Object[]{2, 3}, list.filter(value -> value > 1).toArray());
        assertArrayEquals(new Object[]{2, 3}, list.subList(1, 3).toArray());
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(3));
        assertThrows(IndexOutOfBoundsException.class, () -> list.add(-1, 4));
    }
}
