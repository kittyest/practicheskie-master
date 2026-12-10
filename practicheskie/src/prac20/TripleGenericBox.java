package prac20;

import java.io.Serializable;

public class TripleGenericBox<
        T extends Comparable<T>,
        V extends Animal & Serializable,
        K> {

    private T tObj;
    private V vObj;
    private K kObj;

    public TripleGenericBox(T tObj, V vObj, K kObj) {
        this.tObj = tObj;
        this.vObj = vObj;
        this.kObj = kObj;
    }

    public T getTObj() {
        return tObj;
    }

    public V getVObj() {
        return vObj;
    }

    public K getKObj() {
        return kObj;
    }

    public void printClassNames() {
        System.out.println("Тип T: " + tObj.getClass().getName());
        System.out.println("Тип V: " + vObj.getClass().getName());
        System.out.println("Тип K: " + kObj.getClass().getName());
    }

    public static void main(String[] args) {

        TripleGenericBox<String, Animal, Integer> box =
                new TripleGenericBox<>(
                        "Привет",
                        new Animal("Кот"),
                        2026
                );

        System.out.println("Значения объектов:");
        System.out.println(box.getTObj());
        System.out.println(box.getVObj());
        System.out.println(box.getKObj());

        System.out.println("\nИмена классов:");
        box.printClassNames();
    }
}

