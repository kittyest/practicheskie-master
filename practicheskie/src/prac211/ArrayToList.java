package prac211;

...
        ...}
        }


import java.util.ArrayList;
import java.util.Arrays;

// Задание 1. Конвертация массива строк/чисел в список.
// Метод использует дженерик <T>, поэтому работает с любым типом.
public class ArrayToList {
    // Из массива — в ArrayList
    public static <T> ArrayList<T> toList(T[] array) {
        ArrayList<T> list = new ArrayList<>();
        for (T item : array) {
            list.add(item);
        }
        return list;
    }

    public static void main(String[] args) {
        // Вариант 13: массив чисел
        Integer[] numbers = {13, 1, 3, 7, 21};
        ArrayList<Integer> numberList = toList(numbers);
        System.out.println("Список чисел: " + numberList);

        // Массив строк
        String[] strings = {"тринадцать", "один", "три"};
        ArrayList<String> stringList = toList(strings);
        System.out.println("Список строк: " + stringList);

        // Проверка через Arrays.asList (альтернатива)
        System.out.println("Arrays.asList: " + Arrays.asList(numbers));
    }
}
