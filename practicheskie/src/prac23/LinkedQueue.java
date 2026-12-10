package prac23;

public class LinkedQueue extends AbstractQueue {

    private static class Node {
        Object value;
        Node next;

        Node(Object value) {
            this.value = value;
        }
    }

    private Node head;
    private Node tail;

    @Override
    protected void enqueueImpl(Object element) {
        Node node = new Node(element);

        if (tail == null) {
            head = tail = node;
        } else {
            tail.next = node;
            tail = node;
        }
    }

    @Override
    protected Object elementImpl() {
        return head.value;
    }

    @Override
    protected Object dequeueImpl() {
        Object value = head.value;
        head = head.next;

        if (head == null) {
            tail = null;
        }

        return value;
    }

    @Override
    protected void clearImpl() {
        head = null;
        tail = null;
    }
}