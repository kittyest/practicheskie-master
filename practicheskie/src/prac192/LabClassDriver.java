package prac192;

public class LabClassDriver {
    public static void main(String[] args) {
        Student[] students = {
                new Student("Иванов Иван", 4.2),
                new Student("Петров Петр", 3.8),
                new Student("Сидорова Анна", 4.9),
                new Student("Смирнов Алексей", 4.5),
                new Student("Козлова Мария", 3.5),
                new Student("Вариантов Тринадцатый", 4.7) // вариант 13
        };
        LabClass labClass = new LabClass(students);
        LabClassUI ui = new LabClassUI(labClass);
        ui.run();
    }
}
