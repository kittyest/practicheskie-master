package prac215;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

// Задание 5. Вспомогательные методы newArrayList, newHashSet (T),
// newHashMap (<K, V>) — создают коллекции и помещают туда переданные объекты.
public class Solution {
    @SafeVarargs
    public static <T> ArrayList<T> newArrayList(T... elements) {
        ArrayList<T> list = new ArrayList<>();
        for (T e : elements) {
            list.add(e);
        }
        return list;
    }

    @SafeVarargs
    public static <T> HashSet<T> newHashSet(T... elements) {
        HashSet<T> set = new HashSet<>();
        for (T e : elements) {
            set.add(e);
        }
        return set;
    }

    // Для HashMap: пары ключ-значение передаются через два массива
    public static <K, V> HashMap<K, V> newHashMap(K[] keys, V[] values) {
        if (keys.length != values.length) {
            throw new IllegalArgumentException("Длины массивов ключей и значений должны совпадать");
        }
        HashMap<K, V> map = new HashMap<>();
        for (int i = 0; i < keys.length; i++) {
            map.put(keys[i], values[i]);
        }
        return map;
    }

    public static void main(String[] args) {
        // Вариант 13
        ArrayList<Integer> list = newArrayList(13, 1, 3, 7, 13);
        System.out.println("ArrayList: " + list);

        HashSet<String> set = newHashSet("тринадцать", "один", "три", "тринадцать");
        System.out.println("HashSet (дубликат удалён): " + set);

        HashMap<String, Integer> map = newHashMap(
                new String[]{"a", "b", "c"},
                new Integer[]{13, 1, 3}
        );
        System.out.println("HashMap: " + map);
    }
}
