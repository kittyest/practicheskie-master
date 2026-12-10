package prac20;

public class MinMax<T extends Comparable<T>> {

    private T[] array;

    public MinMax(T[] array) {
        this.array = array;
    }

    public T findMin() {
        if (array == null || array.length == 0) {
            return null;
        }

        T min = array[0];

        for (T item : array) {
            if (item.compareTo(min) < 0) {
                min = item;
            }
        }

        return min;
    }

    public T findMax() {
        if (array == null || array.length == 0) {
            return null;
        }

        T max = array[0];

        for (T item : array) {
            if (item.compareTo(max) > 0) {
                max = item;
            }
        }

        return max;
    }

    public static void main(String[] args) {

        Integer[] numbers = {15, 3, 42, -7, 9};

        MinMax<Integer> minMax = new MinMax<>(numbers);

        System.out.println("Массив чисел:");

        for (Integer number : numbers) {
            System.out.print(number + " ");
        }

        System.out.println("\nМинимальное значение: "
                + minMax.findMin());

        System.out.println("Максимальное значение: "
                + minMax.findMax());
    }
}

