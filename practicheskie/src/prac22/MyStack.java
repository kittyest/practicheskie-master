package prac22;

public class MyStack {
    private final double[] arr;
    private int top;
    private final int capacity;

    public MyStack(int size) {
        if (size <= 0) {
            throw new IllegalArgumentException("Размер стека должен быть больше 0");
        }
        arr = new double[size];
        capacity = size;
        top = -1;
    }

    public void push(double x) {
        if (isFull()) {
            throw new IllegalStateException("Переполнение стека (Stack Overflow)");
        }
        arr[++top] = x;
    }

    public double pop() {
        if (isEmpty()) {
            throw new IllegalStateException("Невозможно выполнить POP для пустого стека");
        }
        return arr[top--];
    }

    public double peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Стек пуст");
        }
        return arr[top];
    }

    public int getSize() {
        return top + 1;
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public boolean isFull() {
        return top == capacity - 1;
    }
}

