package prac23;

public final class ArrayQueueModule {
    private static Object[] elements = new Object[8];
    private static int head = 0;
    private static int size = 0;

    private ArrayQueueModule() {}

    // Инвариант: 0 <= size <= elements.length
    private static void ensureCapacity() {
        if (size == elements.length) {
            Object[] next = new Object[elements.length * 2];

            for (int i = 0; i < size; i++) {
                next[i] = elements[(head + i) % elements.length];
            }

            elements = next;
            head = 0;
        }
    }

    public static void enqueue(Object element) {
        ensureCapacity();
        elements[(head + size) % elements.length] = element;
        size++;
    }

    public static Object element() {
        if (isEmpty()) {
            throw new IllegalStateException("Очередь пуста");
        }
        return elements[head];
    }

    public static Object dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("Очередь пуста");
        }

        Object result = elements[head];
        elements[head] = null;
        head = (head + 1) % elements.length;
        size--;

        if (size == 0) head = 0;

        return result;
    }

    public static int size() {
        return size;
    }

    public static boolean isEmpty() {
        return size == 0;
    }

    public static void clear() {
        elements = new Object[8];
        head = 0;
        size = 0;
    }
}
