package prac19;

import java.util.Scanner;

public class LabClassUI {

    private LabClass labClass;
    private Scanner scanner = new Scanner(System.in);

    public LabClassUI(LabClass labClass) {
        this.labClass = labClass;
    }

    public void run() {
        while (true) {
            System.out.println("\n===== МЕНЮ =====");
            System.out.println("1. Вывести список студентов");
            System.out.println("2. Отсортировать студентов по среднему баллу");
            System.out.println("3. Найти студента по ФИО");
            System.out.println("0. Выход");
            System.out.print("Выберите действие: ");

            String choice = scanner.nextLine();

            switch (choice) {

                case "1":
                    for (StudentRecord student : labClass.getStudents()) {
                        System.out.println(student);
                    }
                    break;

                case "2":
                    labClass.sortByGpa();
                    System.out.println("Список отсортирован:");

                    for (StudentRecord student : labClass.getStudents()) {
                        System.out.println(student);
                    }
                    break;

                case "3":
                    System.out.print("Введите ФИО студента: ");
                    String query = scanner.nextLine();

                    try {
                        StudentRecord found =
                                labClass.findStudentByName(query);

                        System.out.println("Найден: " + found);

                    } catch (StudentNotFoundException |
                             EmptyStringException e) {

                        System.out.println("Ошибка: " + e.getMessage());
                    }
                    break;

                case "0":
                    return;

                default:
                    System.out.println("Неверный пункт меню.");
            }
        }
    }
}

