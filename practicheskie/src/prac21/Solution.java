package prac21;

import java.io.File;
import java.util.*;

public class Solution {

    // Задание 1. Преобразование массива в список
    public static <T> List<T> arrayToList(T[] array) {
        List<T> list = new ArrayList<>();
        Collections.addAll(list, array);
        return list;
    }

    // Задание 2. Получение первых пяти элементов каталога
    public static List<String> listDirectoryFirstFive(String dirPath) {
        File dir = new File(dirPath);
        List<String> fileList = new ArrayList<>();

        if (dir.exists() && dir.isDirectory()) {
            String[] files = dir.list();

            if (files != null) {
                Collections.addAll(fileList, files);
            }
        } else {
            System.out.println(
                    "Указанный путь не является директорией или не существует."
            );
            return fileList;
        }

        System.out.println("Первые 5 элементов каталога '" + dirPath + "':");

        for (int i = 0; i < Math.min(5, fileList.size()); i++) {
            System.out.println((i + 1) + ". " + fileList.get(i));
        }

        return fileList;
    }

    public static void main(String[] args) {

        // Проверка задания 1
        String[] strArr = {"Java", "Generics", "Type Erasure"};

        List<String> strList = arrayToList(strArr);

        System.out.println("Задание 1 (Список из массива): " + strList);

        // Проверка задания 2 и 3
        Long[] longArr = {100L, 200L, 300L};

        GenericArrayHolder<Long> holder =
                new GenericArrayHolder<>(longArr);

        System.out.println(
                "Задание 2-3 (Элемент с индексом 1): "
                        + holder.getElementByIndex(1)
        );

        // Проверка задания 4
        listDirectoryFirstFive(".");
    }
}
