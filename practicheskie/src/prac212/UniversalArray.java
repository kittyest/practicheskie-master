package prac212;

// Задание 2. Класс, который хранит массив любых типов данных.
// Внутри — Object[], снаружи — типизированный доступ через дженерики.
public class UniversalArray<T> {
    private Object[] data;
    private int size;

    public UniversalArray(int capacity) {
        if (capacity < 0) {
            throw new IllegalArgumentException("Ёмкость не может быть отрицательной");
        }
        this.data = new Object[capacity];
        this.size = 0;
    }

    public void add(T item) {
        if (size >= data.length) {
            // расширяем массив вдвое
            Object[] newData = new Object[data.length == 0 ? 1 : data.length * 2];
            System.arraycopy(data, 0, newData, 0, data.length);
            data = newData;
        }
        data[size++] = item;
    }

    @SuppressWarnings("unchecked")
    public T get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        return (T) data[index]; // стирание типов — приведение вставлено компилятором
    }

    public int size() {
        return size;
    }

    public static void main(String[] args) {
        // Вариант 13: работа с разными типами
        UniversalArray<Integer> ints = new UniversalArray<>(2);
        ints.add(13);
        ints.add(1);
        ints.add(3);
        System.out.println("ints[0] = " + ints.get(0));

        UniversalArray<String> strings = new UniversalArray<>(2);
        strings.add("тринадцать");
        strings.add("вариант");
        System.out.println("strings[1] = " + strings.get(1));

        UniversalArray<Long> longs = new UniversalArray<>(2);
        longs.add(13L);
        longs.add(13000000000L);
        System.out.println("longs[1] = " + longs.get(1));
    }
}
