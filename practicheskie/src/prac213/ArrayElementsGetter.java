package prac213;

// Задание 3. Метод, возвращающий любой элемент массива по индексу.
public class ArrayElementGetter {
    // Дженерик-метод: возвращает элемент любого массива по индексу
    public static <T> T getElement(T[] array, int index) {
        if (array == null) {
            throw new IllegalArgumentException("Массив не может быть null");
        }
        if (index < 0 || index >= array.length) {
            throw new IndexOutOfBoundsException(
                    "Index: " + index + ", Length: " + array.length);
        }
        return array[index];
    }

    public static void main(String[] args) {
        // Вариант 13: индекс 1 (второй элемент)
        Integer[] numbers = {13, 1, 3, 7};
        System.out.println("numbers[1] = " + getElement(numbers, 1));

        String[] words = {"ноль", "тринадцать", "два"};
        System.out.println("words[1] = " + getElement(words, 1));

        Double[] doubles = {1.3, 13.13, 3.14};
        System.out.println("doubles[1] = " + getElement(doubles, 1));
    }
}
