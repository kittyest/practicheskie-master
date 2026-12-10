package prac204;

// Обобщённый класс для поиска min и max в массиве.
// T должен реализовывать Comparable, чтобы можно было сравнивать элементы.
public class MinMax<T extends Comparable<T>> {
    private T[] array;

    public MinMax(T[] array) {
        this.array = array;
    }

    public T min() {
        if (array == null || array.length == 0) {
            throw new IllegalStateException("Массив пуст");
        }

        T min = array[0];
        for (T item : array) {
            if (item.compareTo(min) < 0) {
                min = item;
            }
        }
        return min;
    }

    public T max() {
        if (array == null || array.length == 0) {
            throw new IllegalStateException("Массив пуст");
        }

        T max = array[0];
        for (T item : array) {
            if (item.compareTo(max) > 0) {
                max = item;
            }
        }
        return max;
    }
}
