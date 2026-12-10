package prac18;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Exception1 exception1 = new Exception1();
        Exception2 exception2 = new Exception2();
        ThrowsDemo throwsDemo = new ThrowsDemo();

        while (true) {

            System.out.println("\n===== ПРАКТИЧЕСКАЯ РАБОТА №18 =====");
            System.out.println("1. Задание 1 - Деление на ноль");
            System.out.println("2. Задание 2 - Обработка исключений");
            System.out.println("3. Задание 3 - Общее исключение Exception");
            System.out.println("4. Задание 4 - Использование finally");
            System.out.println("5. Задание 5 - Генерация исключения");
            System.out.println("6. Задание 6 - Передача исключения");
            System.out.println("7. Задания 7 и 8 - Ввод ключа с повторением");
            System.out.println("0. Выход");

            System.out.print("Выберите действие: ");

            String choice = scanner.nextLine();

            switch (choice) {

                case "1":
                    System.out.println("\n--- Шаг 1 ---");

                    try {
                        exception1.exceptionDemo1();
                    } catch (ArithmeticException e) {
                        System.out.println("Ошибка: деление на ноль!");
                    }

                    System.out.println("\n--- Шаг 2 ---");
                    exception1.exceptionDemo2();

                    System.out.println("\n--- Шаг 3 ---");
                    exception1.exceptionDemo3();
                    break;

                case "2":
                    exception2.exceptionDemo(scanner);
                    break;

                case "3":
                    exception2.exceptionDemoGeneral(scanner);
                    break;

                case "4":
                    exception2.exceptionDemoFinally(scanner);
                    break;

                case "5":
                    System.out.print("Введите ключ (или null): ");
                    String key = scanner.nextLine();

                    try {
                        if (key.equalsIgnoreCase("null")) {
                            throwsDemo.getDetails(null);
                        } else {
                            throwsDemo.getDetails(key);
                            System.out.println("Ключ принят: " + key);
                        }

                    } catch (NullPointerException e) {
                        System.out.println("Исключение: " + e.getMessage());
                    }
                    break;

                case "6":
                    System.out.print("Введите ключ (или null): ");
                    String messageKey = scanner.nextLine();

                    try {
                        if (messageKey.equalsIgnoreCase("null")) {
                            throwsDemo.printMessage(null);
                        } else {
                            throwsDemo.printMessage(messageKey);
                        }

                    } catch (NullPointerException e) {
                        System.out.println("Исключение обработано: "
                                + e.getMessage());
                    }
                    break;

                case "7":
                    throwsDemo.getKey(scanner);
                    break;

                case "0":
                    System.out.println("Программа завершена.");
                    scanner.close();
                    return;

                default:
                    System.out.println("Неверный пункт меню!");
            }
        }
    }
}

