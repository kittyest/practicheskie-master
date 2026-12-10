package prac23;

public class PriorityQueueDemo {

    public static void main(String[] args) {

        PriorityQueue queue = new PriorityQueue();

        queue.enqueue("A", 1);
        queue.enqueue("B", 3);
        queue.enqueue("C", 2);

        while (!queue.isEmpty()) {
            System.out.println(queue.dequeue());
        }
    }
}
