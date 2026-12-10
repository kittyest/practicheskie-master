package prac23;

public class PriorityQueue {

    private static class Element {
        Object value;
        int priority;

        Element(Object value, int priority) {
            this.value = value;
            this.priority = priority;
        }
    }

    private final java.util.PriorityQueue<Element> queue =
            new java.util.PriorityQueue<>(
                    (a, b) -> Integer.compare(b.priority, a.priority)
            );

    public void enqueue(Object value, int priority) {
        queue.add(new Element(value, priority));
    }

    public Object element() {
        if (queue.isEmpty()) {
            throw new IllegalStateException("Очередь пуста");
        }
        return queue.peek().value;
    }

    public Object dequeue() {
        if (queue.isEmpty()) {
            throw new IllegalStateException("Очередь пуста");
        }
        return queue.poll().value;
    }

    public int size() {
        return queue.size();
    }

    public boolean isEmpty() {
        return queue.isEmpty();
    }

    public void clear() {
        queue.clear();
    }
}
