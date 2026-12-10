package prac192;

import java.util.Arrays;
import java.util.Comparator;

public class LabClass {
    private Student[] students;

    public LabClass(Student[] students) {
        this.students = students;
    }

    // Сортировка студентов по среднему баллу (по убыванию)
    public void sortByAverageMark() {
        Arrays.sort(students, Comparator.comparingDouble(Student::getAverageMark).reversed());
    }

    // Поиск студента по ФИО — если не найден, выбрасываем собственное исключение
    public Student findByName(String name) throws StudentNotFoundException, EmptyStringException {
        if (name == null || name.trim().isEmpty()) {
            throw new EmptyStringException("ФИО не может быть пустой строкой");
        }

        for (Student s : students) {
            if (s.getName().equalsIgnoreCase(name.trim())) {
                return s;
            }
        }

        throw new StudentNotFoundException("Студент с ФИО '" + name + "' не найден");
    }

    public Student[] getStudents() {
        return students;
    }

    public void printAll() {
        for (Student s : students) {
            System.out.println(s);
        }
    }
}