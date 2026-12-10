package prac23;

public abstract class AbstractQueue implements Queue {
    protected int size;

    protected abstract void enqueueImpl(Object element);

    protected abstract Object elementImpl();

    protected abstract Object dequeueImpl();

    protected abstract void clearImpl();

    @Override
    public final void enqueue(Object element) {
        enqueueImpl(element);
        size++;
    }

    @Override
    public final Object element() {
        if (isEmpty()) {
            throw new IllegalStateException("Очередь пуста");
        }
        return elementImpl();
    }

    @Override
    public final Object dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("Очередь пуста");
        }

        Object result = dequeueImpl();
        size--;
        return result;
    }

    @Override
    public final int size() {
        return size;
    }

    @Override
    public final boolean isEmpty() {
        return size == 0;
    }

    @Override
    public final void clear() {
        clearImpl();
        size = 0;
    }
}
