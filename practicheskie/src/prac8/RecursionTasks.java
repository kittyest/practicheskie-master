package prac8;

import java.util.Scanner;

public class RecursionTasks {

    public static void task13_oddPositions() {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        if (n > 0) {
            System.out.println("Нечетная позиция: " + n); // Печатаем нечетный по счету элемент
            int next = scanner.nextInt();
            if (next > 0) {
                task13_oddPositions();
            }
        }
    }

    // ЗАДАНИЕ 14: Цифры числа слева направо (только рекурсия и целочисленная арифметика)
    public static String task14_leftToRight(int n) {
        if (n < 10) {
            return Integer.toString(n);
        } else {
            return task14_leftToRight(n / 10) + " " + (n % 10);
        }
    }

    // ЗАДАНИЕ 15: Цифры числа справа налево (в обратном порядке)
    public static int task15_rightToLeft(int n) {
        System.out.print((n % 10) + " ");
        if (n >= 10) {
            return task15_rightToLeft(n / 10);
        }
        return 0;
    }

    public static void main(String[] args) {
        System.out.println("=== ЗАДАНИЕ 14 (Цифры числа 15389 слева направо) ===");
        System.out.println(task14_leftToRight(15389));

        System.out.println("\n=== ЗАДАНИЕ 15 (Цифры числа 15389 справа налево) ===");
        task15_rightToLeft(15389);

        System.out.println("\n\n=== ЗАДАНИЕ 13 (Вводите числа через Enter, для конца введите 0) ===");
        task13_oddPositions();
    }
}
