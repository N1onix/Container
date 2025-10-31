import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ContainerTest {

    @Test
    void testAddAndGet() {
        Container<String> container = new Container<>();
        container.add("A");
        container.add("M");
        container.add("I");

        assertEquals(3, container.size());
        assertEquals("A", container.get(0));
        assertEquals("M", container.get(1));
        assertEquals("I", container.get(2));
    }

    @Test
    void testRemove() {
        Container<Integer> container = new Container<>();
        container.add(1);
        container.add(2);
        container.add(3);

        container.remove(1); // удаляем 2
        assertEquals(2, container.size());
        assertEquals(1, container.get(0));
        assertEquals(3, container.get(1));

        container.remove(0); // удаляем 1
        assertEquals(1, container.size());
        assertEquals(3, container.get(0));

        container.remove(0); // удаляем 3
        assertEquals(0, container.size());
    }

    @Test
    void testIndexOutOfBounds() {
        Container<String> container = new Container<>();
        container.add("V");

        assertThrows(IndexOutOfBoundsException.class, () -> container.get(-1));
        assertThrows(IndexOutOfBoundsException.class, () -> container.get(1));
        assertThrows(IndexOutOfBoundsException.class, () -> container.remove(1));
    }
}