package prac23;

public class ArrayQueue {
    private Object[] elements = new Object[8];
    private int head = 0;
    private int size = 0;

    private void ensureCapacity() {
        if (size == elements.length) {
            Object[] next = new Object[elements.length * 2];

            for (int i = 0; i < size; i++) {
                next[i] = elements[(head + i) % elements.length];
            }

            elements = next;
            head = 0;
        }
    }

    public void enqueue(Object value) {
        ensureCapacity();
        elements[(head + size) % elements.length] = value;
        size++;
    }

    public Object element() {
        if (isEmpty()) {
            throw new IllegalStateException("Очередь пуста");
        }
        return elements[head];
    }

    public Object dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("Очередь пуста");
        }

        Object value = elements[head];
        elements[head] = null;
        head = (head + 1) % elements.length;
        size--;

        if (size == 0) head = 0;

        return value;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void clear() {
        elements = new Object[8];
        head = 0;
        size = 0;
    }
}
