package prac20;

public class Calculator {

    public static <T extends Number, U extends Number>
    double sum(T a, U b) {
        return a.doubleValue() + b.doubleValue();
    }

    public static <T extends Number, U extends Number>
    double multiply(T a, U b) {
        return a.doubleValue() * b.doubleValue();
    }

    public static <T extends Number, U extends Number>
    double divide(T a, U b) {
        if (b.doubleValue() == 0.0) {
            throw new ArithmeticException("Деление на ноль!");
        }

        return a.doubleValue() / b.doubleValue();
    }

    public static <T extends Number, U extends Number>
    double subtraction(T a, U b) {
        return a.doubleValue() - b.doubleValue();
    }

    public static void main(String[] args) {

        System.out.println("Сумма (10 + 5.5): "
                + Calculator.sum(10, 5.5));

        System.out.println("Умножение (4 * 2.5): "
                + Calculator.multiply(4, 2.5));

        System.out.println("Деление (15 / 2): "
                + Calculator.divide(15L, 2));

        System.out.println("Вычитание (20.5 - 8): "
                + Calculator.subtraction(20.5, 8));
    }
}

