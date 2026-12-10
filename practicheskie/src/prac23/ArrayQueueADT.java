package prac23;

public final class ArrayQueueADT {
    private Object[] elements = new Object[8];
    private int head = 0;
    private int size = 0;

    private ArrayQueueADT() {}

    public static ArrayQueueADT create() {
        return new ArrayQueueADT();
    }

    private static void ensureCapacity(ArrayQueueADT q) {
        if (q.size == q.elements.length) {
            Object[] next = new Object[q.elements.length * 2];

            for (int i = 0; i < q.size; i++) {
                next[i] = q.elements[(q.head + i) % q.elements.length];
            }

            q.elements = next;
            q.head = 0;
        }
    }

    public static void enqueue(ArrayQueueADT q, Object value) {
        ensureCapacity(q);
        q.elements[(q.head + q.size) % q.elements.length] = value;
        q.size++;
    }

    public static Object element(ArrayQueueADT q) {
        if (isEmpty(q)) {
            throw new IllegalStateException("Очередь пуста");
        }
        return q.elements[q.head];
    }

    public static Object dequeue(ArrayQueueADT q) {
        if (isEmpty(q)) {
            throw new IllegalStateException("Очередь пуста");
        }

        Object value = q.elements[q.head];
        q.elements[q.head] = null;
        q.head = (q.head + 1) % q.elements.length;
        q.size--;

        if (q.size == 0) q.head = 0;

        return value;
    }

    public static int size(ArrayQueueADT q) {
        return q.size;
    }

    public static boolean isEmpty(ArrayQueueADT q) {
        return q.size == 0;
    }

    public static void clear(ArrayQueueADT q) {
        q.elements = new Object[8];
        q.head = 0;
        q.size = 0;
    }
}
