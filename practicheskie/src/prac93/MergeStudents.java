package prac9_3;

import java.util.LinkedList;
import java.util.List;

class Student implements Comparable<Student> {
    private int id;
    private String firstName;
    private String lastName;
    private String specialty;
    private int course;
    private String group;
    private double gpa;

    public Student(int id, String firstName, String lastName, String specialty, int course, String group, double gpa) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.specialty = specialty;
        this.course = course;
        this.group = group;
        this.gpa = gpa;
    }

    @Override
    public int compareTo(Student other) {
        return Integer.compare(this.id, other.id);
    }

    @Override
    public String toString() {
        return String.format("ID: %3d | %-10s %-10s | Курс: %d | Группа: %-8s | Балл: %.2f",
                id, firstName, lastName, course, group, gpa);
    }
}

public class MergeStudentLists {

    public static List<Student> mergeSortList(List<Student> list) {
        if (list.size() <= 1) {
            return list;
        }
        int mid = list.size() / 2;
        List<Student> left = new LinkedList<>(list.subList(0, mid));
        List<Student> right = new LinkedList<>(list.subList(mid, list.size()));

        return mergeLists(mergeSortList(left), mergeSortList(right));
    }

    public static List<Student> mergeLists(List<Student> left, List<Student> right) {
        List<Student> result = new LinkedList<>();
        int i = 0, j = 0;

        while (i < left.size() && j < right.size()) {
            if (left.get(i).compareTo(right.get(j)) <= 0) {
                result.add(left.get(i++));
            } else {
                result.add(right.get(j++));
            }
        }
        while (i < left.size()) result.add(left.get(i++));
        while (j < right.size()) result.add(right.get(j++));

        return result;
    }

    public static void main(String[] args) {
        List<Student> list1 = new LinkedList<>();
        list1.add(new Student(105, "Анна", "Смирнова", "ИТ", 2, "ИКБО-01", 4.8));
        list1.add(new Student(101, "Иван", "Петров", "ИТ", 1, "ИКБО-02", 3.9));

        List<Student> list2 = new LinkedList<>();
        list2.add(new Student(104, "Елена", "Козлова", "ИТ", 1, "ИКБО-05", 4.6));
        list2.add(new Student(102, "Олег", "Сидоров", "ИБ", 2, "БИСО-01", 4.2));

        List<Student> combined = new LinkedList<>(list1);
        combined.addAll(list2);

        List<Student> sortedList = mergeSortList(combined);

        System.out.println("=== Объединенный и отсортированный слиянием СПИСОК студентов ===");
        for (Student s : sortedList) {
            System.out.println(s);
        }
    }
}
