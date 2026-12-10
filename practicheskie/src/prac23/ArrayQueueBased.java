package prac23;

public class ArrayQueueBased extends AbstractQueue {

    private Object[] data = new Object[8];
    private int head;

    private void ensureCapacity() {
        if (size == data.length) {
            Object[] next = new Object[data.length * 2];

            for (int i = 0; i < size; i++) {
                next[i] = data[(head + i) % data.length];
            }

            data = next;
            head = 0;
        }
    }

    @Override
    protected void enqueueImpl(Object element) {
        ensureCapacity();
        data[(head + size) % data.length] = element;
    }

    @Override
    protected Object elementImpl() {
        return data[head];
    }

    @Override
    protected Object dequeueImpl() {
        Object value = data[head];
        data[head] = null;
        head = (head + 1) % data.length;
        return value;
    }

    @Override
    protected void clearImpl() {
        data = new Object[8];
        head = 0;
    }
}
