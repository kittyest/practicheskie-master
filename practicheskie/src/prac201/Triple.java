package prac201;

import java.io.Serializable;

// Обобщённый класс с тремя параметрами (T, V, K) и ограничениями:
// T — реализует Comparable
// V — реализует Serializable и расширяет Animal
// K — без ограничений (для варианта 13: K должен быть Number,
// чтобы использовать в расчётах, если нужно; можно убрать extends Number)
public class Triple<T extends Comparable<T>,
        V extends Animal & Serializable,
        K extends Number> {
    private T first;
    private V second;
    private K third;

    public Triple(T first, V second, K third) {
        this.first = first;
        this.second = second;
        this.third = third;
    }

    public T getFirst() {
        return first;
    }

    public V getSecond() {
        return second;
    }

    public K getThird() {
        return third;
    }

    // Вывод имён классов трёх переменных
    public void printClassNames() {
        System.out.println("T = " + first.getClass().getName());
        System.out.println("V = " + second.getClass().getName());
        System.out.println("K = " + third.getClass().getName());
    }

    @Override
    public String toString() {
        return "Triple{" +
                "first=" + first +
                ", second=" + second +
                ", third=" + third +
                '}';
    }
}
