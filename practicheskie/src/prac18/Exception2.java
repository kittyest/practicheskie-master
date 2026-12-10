package prac18;

import java.util.Scanner;

public class Exception2 {

    public void exceptionDemo(Scanner scanner) {
        try {
            System.out.print("Enter an integer: ");
            String intString = scanner.nextLine();

            int i = Integer.parseInt(intString);

            System.out.println(2 / i);

        } catch (NumberFormatException e) {
            System.out.println("Ошибка: введено не целое число!");

        } catch (ArithmeticException e) {
            System.out.println("Ошибка: деление на ноль!");

        }
    }

    public void exceptionDemoGeneral(Scanner scanner) {
        try {
            System.out.print("Enter an integer: ");
            String intString = scanner.nextLine();

            int i = Integer.parseInt(intString);

            System.out.println(2 / i);

        } catch (Exception e) {
            System.out.println("Обнаружена ошибка: " + e);
        }
    }

    public void exceptionDemoFinally(Scanner scanner) {
        try {
            System.out.print("Enter an integer: ");
            String intString = scanner.nextLine();

            int i = Integer.parseInt(intString);

            System.out.println(2 / i);

        } catch (NumberFormatException e) {
            System.out.println("Ошибка: введено не целое число!");

        } catch (ArithmeticException e) {
            System.out.println("Ошибка: деление на ноль!");

        } finally {
            System.out.println("Блок finally выполнен.");
        }
    }
}

