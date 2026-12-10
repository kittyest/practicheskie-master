package prac19;

import java.util.Arrays;

public class LabClass {

    private StudentRecord[] students;

    public LabClass(StudentRecord[] students) {
        this.students = students;
    }

    public StudentRecord[] getStudents() {
        return students;
    }

    public void sortByGpa() {
        Arrays.sort(students);
    }

    public StudentRecord findStudentByName(String name)
            throws StudentNotFoundException {

        if (name == null || name.trim().isEmpty()) {
            throw new EmptyStringException(
                    "Поисковый запрос не может быть пустым!"
            );
        }

        for (StudentRecord student : students) {
            if (student.getFullName().equalsIgnoreCase(name.trim())) {
                return student;
            }
        }

        throw new StudentNotFoundException(
                "Студент с ФИО '" + name + "' не найден."
        );
    }
}

