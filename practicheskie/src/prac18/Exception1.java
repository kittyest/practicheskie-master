package prac18;

public class Exception1 {

    // Шаг 1. Деление целых чисел на ноль
    public void exceptionDemo1() {
        System.out.println(2 / 0);
    }

    // Шаг 2. Деление вещественных чисел на ноль
    public void exceptionDemo2() {
        System.out.println(2.0 / 0.0);
    }

    // Шаг 3. Обработка исключения try-catch
    public void exceptionDemo3() {
        try {
            System.out.println(2 / 0);
        } catch (ArithmeticException e) {
            System.out.println("Attempted division by zero");
        }
    }
}

