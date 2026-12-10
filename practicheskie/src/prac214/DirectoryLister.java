package prac214;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

// Задание 4. Сохранить содержимое каталога в список и вывести первые 5 элементов.
public class DirectoryLister {
    public static List<String> listDirectory(String path) {
        File dir = new File(path);
        List<String> result = new ArrayList<>();

        if (!dir.exists()) {
            throw new IllegalArgumentException("Каталог не существует: " + path);
        }
        if (!dir.isDirectory()) {
            throw new IllegalArgumentException("Это не каталог: " + path);
        }

        File[] files = dir.listFiles();
        if (files != null) {
            for (File f : files) {
                result.add(f.getName());
            }
        }
        return result;
    }

    public static void printFirstFive(List<String> list) {
        int limit = Math.min(5, list.size());
        for (int i = 0; i < limit; i++) {
            System.out.println((i + 1) + ". " + list.get(i));
        }
        if (list.isEmpty()) {
            System.out.println("Каталог пуст.");
        }
    }

    public static void main(String[] args) {
        // Для варианта 13: выводим содержимое текущей папки проекта
        String path = "."; // текущий каталог
        List<String> content = listDirectory(path);

        System.out.println("Всего элементов в каталоге: " + content.size());
        System.out.println("Первые 5 элементов:");
        printFirstFive(content);
    }
}
