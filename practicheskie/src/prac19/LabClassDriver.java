package prac19;

public class LabClassDriver {

    public static void main(String[] args) {

        StudentRecord[] initialStudents = {
                new Student("Иванов Иван Иванович", 4.2),
                new Student("Почков Илья Петрович", 4.95),
                new Student("Петров Петр Петрович", 3.8),
                new Student("Сидорова Анна Сергеевна", 4.7)
        };

        LabClass labClass = new LabClass(initialStudents);

        LabClassUI ui = new LabClassUI(labClass);

        ui.run();
    }
}

