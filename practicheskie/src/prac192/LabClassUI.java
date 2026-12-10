package prac192;

import java.util.Scanner;

public class LabClassUI {
    private final LabClass labClass;
    private final Scanner scanner;

    public LabClassUI(LabClass labClass) {
        this.labClass = labClass;
        this.scanner = new Scanner(System.in);
    }

    public void run() {
        boolean running = true;

        while (running) {
            System.out.println("\n=== Меню ===");
            System.out.println("1. Показать всех студентов");
            System.out.println("2. Сортировать по среднему баллу");
            System.out.println("3. Найти студента по ФИО");
            System.out.println("0. Выход");
            System.out.print("Выбор: ");

            String choice = scanner.nextLine().trim();

            try {
                switch (choice) {
                    case "1":
                        labClass.printAll();
                        break;
                    case "2":
                        labClass.sortByAverageMark();
                        System.out.println("Отсортировано:");
                        labClass.printAll();
                        break;
                    case "3":
                        System.out.print("Введите ФИО для поиска: ");
                        String name = scanner.nextLine();
                        Student s = labClass.findByName(name);
                        System.out.println("Найден: " + s);
                        break;
                    case "0":
                        running = false;
                        System.out.println("Выход...");
                        break;
                    default:
                        System.out.println("Неверный пункт меню.");
                }
            } catch (EmptyStringException e) {
                System.out.println("Ошибка ввода: " + e.getMessage());
            } catch (StudentNotFoundException e) {
                System.out.println("Ошибка поиска: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Общая ошибка: " + e.getMessage());
            }
        }
        scanner.close();
    }
}
