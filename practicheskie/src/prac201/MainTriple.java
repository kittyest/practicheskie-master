package prac201;

public class MainTriple {
    public static void main(String[] args) {
// T = Integer (реализует Comparable)
// V = Animal (реализует Serializable)
// K = Double (Number) — для варианта 13
        Triple<Integer, Animal, Double> triple =
                new Triple<>(13, new Animal("Тринадцатый"), 13.13);
        System.out.println(triple);
        System.out.println("--- Имена классов ---");
        triple.printClassNames();
    }
}
