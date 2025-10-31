/**
 * Класс контейнера для хранения произвольного количества объектов.
 * Реализован на основе связного списка. 
 * Позволяет добавлять, извлекать и удалять элементы.
 *
 * @param <T> Тип хранимых объектов
 */
public class Container<T> {

    /**
     * Внутренний класс узла связного списка
     */
    private static class Node<T> {
        T value;
        Node<T> next;

        Node(T value) {
            this.value = value;
        }
    }

    private Node<T> head;
    private Node<T> tail;
    private int size;

    /**
     * Добавляет элемент в конец контейнера.
     *
     * @param data элемент для добавления
     */
    public void add(T data) {
        Node<T> newNode = new Node<>(data);
        if (head == null) {
            head = newNode;
        } else {
            tail.next = newNode;
        }
        tail = newNode;
        size++;
    }

    /**
     * Возвращает элемент по указанному индексу.
     *
     * @param index индекс элемента начиная с 0
     * @return элемент по индексу
     * @throws IndexOutOfBoundsException если индекс некорректен
     */
    public T get(int index) {
        checkIndex(index);
        Node<T> current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current.value;
    }

    /**
     * Удаляет элемент по указанному индексу.
     *
     * @param index индекс элемента для удаления начиная с 0
     * @throws IndexOutOfBoundsException если индекс некорректен
     */
    public void remove(int index) {
        checkIndex(index);
        if (index == 0) {
            head = head.next;
            if (head == null) tail = null; // если список стал пустым
        } else {
            Node<T> current = head;
            for (int i = 0; i < index - 1; i++) {
                current = current.next;
            }
            current.next = current.next.next;
            if (current.next == null) tail = current; // если удалили последний элемент
        }
        size--;
    }

    /**
     * Возвращает количество элементов в контейнере.
     *
     * @return размер контейнера
     */
    public int size() {
        return size;
    }

    /**
     * Проверяет корректность индекса.
     *
     * @param index индекс для проверки
     * @throws IndexOutOfBoundsException если индекс некорректен
     */
    private void checkIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
    }
}
