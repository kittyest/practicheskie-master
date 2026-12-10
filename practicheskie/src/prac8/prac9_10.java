package prac9_10;

import java.util.Arrays;
import java.util.Comparator;

// ЗАДАНИЕ 1 (Прак 9 и 10): Класс Student с Comparable (по ID) и всеми полями
class Student implements Comparable<Student> {
    private int id;
    private String firstName;
    private String lastName;
    private String specialty;
    private int course;
    private String group;
    private double gpa; // Средний балл

    public Student(int id, String firstName, String lastName, String specialty, int course, String group, double gpa) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.specialty = specialty;
        this.course = course;
        this.group = group;
        this.gpa = gpa;
    }

    public int getId() { return id; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public double getGpa() { return gpa; }

    @Override
    public int compareTo(Student other) {
        return Integer.compare(this.id, other.id);
    }

    @Override
    public String toString() {
        return String.format("ID: %3d | %-10s %-10s | Курс: %d | Группа: %-8s | Балл (GPA): %.2f",
                id, firstName, lastName, course, group, gpa);
    }
}

// ЗАДАНИЕ 2 и 3 (Прак 9 и 10): Главный класс с Comparator, QuickSort, InsertionSort и MergeSort
public class SortingStudentsByGPA implements Comparator<Student> {
    private Student[] iDNumber;

    @Override
    public int compare(Student s1, Student s2) {
        return Double.compare(s2.getGpa(), s1.getGpa());
    }
    public void setArray(Student[] students) {
        this.iDNumber = students;
    }

    public void outArray() {
        for (Student s : iDNumber) {
            System.out.println(s);
        }
    }

    public void insertionSortById() {
        for (int i = 1; i < iDNumber.length; i++) {
            Student key = iDNumber[i];
            int j = i - 1;
            while (j >= 0 && iDNumber[j].compareTo(key) > 0) {
                iDNumber[j + 1] = iDNumber[j];
                j--;
            }
            iDNumber[j + 1] = key;
        }
    }

    // Прак 9 и 10 Задание 2: Быстрая сортировка (QuickSort) по убыванию GPA
    public void quicksort(int low, int high) {
        if (low >= high) return;
        Student pivot = iDNumber[low + (high - low) / 2];
        int i = low, j = high;
        while (i <= j) {
            while (compare(iDNumber[i], pivot) < 0) i++;
            while (compare(iDNumber[j], pivot) > 0) j--;
            if (i <= j) {
                Student temp = iDNumber[i];
                iDNumber[i] = iDNumber[j];
                iDNumber[j] = temp;
                i++;
                j--;
            }
        }
        if (low < j) quicksort(low, j);
        if (high > i) quicksort(i, high);
    }

    // Прак 10 Задание 2 (пункт 4): Сортировка по другому полю (по фамилии)
    public void sortByLastName() {
        Arrays.sort(iDNumber, Comparator.comparing(Student::getLastName));
    }

    // Прак 9 и 10 Задание 3: Сортировка слиянием (Merge Sort) и объединение двух списков
    public static Student[] mergeSort(Student[] array) {
        if (array.length <= 1) return array;
        int mid = array.length / 2;
        Student[] left = mergeSort(Arrays.copyOfRange(array, 0, mid));
        Student[] right = mergeSort(Arrays.copyOfRange(array, mid, array.length));
        return merge(left, right);
    }

    private static Student[] merge(Student[] left, Student[] right) {
        Student[] result = new Student[left.length + right.length];
        int i = 0, j = 0, k = 0;
        while (i < left.length && j < right.length) {
            if (left[i].compareTo(right[j]) <= 0) {
                result[k++] = left[i++];
            } else {
                result[k++] = right[j++];
            }
        }
        while (i < left.length) result[k++] = left[i++];
        while (j < right.length) result[k++] = right[j++];
        return result;
    }

    public static void main(String[] args) {
        SortingStudentsByGPA sorter = new SortingStudentsByGPA();

        Student[] list1 = {
                new Student(105, "Анна", "Смирнова", "ИТ", 2, "ИКБО-01", 4.8),
                new Student(101, "Иван", "Петров", "ИТ", 1, "ИКБО-02", 3.9),
                new Student(103, "Мария", "Иванова", "ПИ", 3, "ИКБО-03", 5.0)
        };

        sorter.setArray(list1);

        System.out.println("--- 1. Сортировка вставками по ID (Прак 9, Зад. 1) ---");
        sorter.insertionSortById();
        sorter.outArray();

        System.out.println("\n--- 2. Быстрая сортировка QuickSort по убыванию GPA (Прак 9 и 10, Зад. 2) ---");
        sorter.quicksort(0, list1.length - 1);
        sorter.outArray();

        System.out.println("\n--- 3. Сортировка по Фамилии (Прак 10, Зад. 2 п. 4) ---");
        sorter.sortByLastName();
        sorter.outArray();

        // Прак 9 и 10 Задание 3: Объединение двух списков через Merge Sort
        Student[] list2 = {
                new Student(102, "Олег", "Сидоров", "ИБ", 2, "БИСО-01", 4.2),
                new Student(104, "Елена", "Козлова", "ИТ", 1, "ИКБО-05", 4.6)
        };

        Student[] combined = new Student[list1.length + list2.length];
        System.arraycopy(list1, 0, combined, 0, list1.length);
        System.arraycopy(list2, 0, combined, list1.length, list2.length);

        System.out.println("\n--- 4. Объединение двух списков сортировкой слиянием (Merge Sort) ---");
        Student[] mergedSorted = mergeSort(combined);
        for (Student s : mergedSorted) {
            System.out.println(s);
        }
    }
}
