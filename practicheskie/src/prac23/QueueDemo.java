package prac23;

public class QueueDemo {
    public static void main(String[] args) {

        System.out.println("ArrayQueueModule");

        ArrayQueueModule.enqueue("A");
        ArrayQueueModule.enqueue("B");

        System.out.println(ArrayQueueModule.element());
        System.out.println(ArrayQueueModule.dequeue());
        System.out.println(ArrayQueueModule.size());

        ArrayQueueModule.clear();

        System.out.println("\nArrayQueueADT");

        ArrayQueueADT adt = ArrayQueueADT.create();

        ArrayQueueADT.enqueue(adt, 10);
        ArrayQueueADT.enqueue(adt, 20);

        System.out.println(ArrayQueueADT.element(adt));
        System.out.println(ArrayQueueADT.dequeue(adt));

        System.out.println("\nArrayQueue");

        ArrayQueue array = new ArrayQueue();

        array.enqueue(1);
        array.enqueue(2);

        System.out.println(array.dequeue());
        System.out.println(array.size());

        System.out.println("\nLinkedQueue");

        Queue linked = new LinkedQueue();

        linked.enqueue("one");
        linked.enqueue("two");

        System.out.println(linked.element());
        System.out.println(linked.dequeue());

        System.out.println("\nArrayQueueBased");

        Queue based = new ArrayQueueBased();

        based.enqueue(100);
        based.enqueue(200);

        System.out.println(based.dequeue());
        System.out.println(based.size());
    }
}