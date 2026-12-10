package prac7;

interface MathCalculable {
    double PI = 3.141592653589793;

    double power(double x, double n);
    double complexModulus(double a, double b);

public class MathFunc implements MathCalculable {

    @Override
    public double power(double x, double n) {
        return Math.pow(x, n);
    }

    @Override
    public double complexModulus(double a, double b) {
        return Math.sqrt(a * a + b * b);
    }

    public double getCircleLength(double radius) {
        return 2 * PI * radius;
    }

    public static void main(String[] args) {
        MathCalculable mc1 = new MathFunc();

        System.out.println("2 в степени 5 = " + mc1.power(2, 5));
        System.out.println("Модуль комплексного числа (3 + 4i) = " + mc1.complexModulus(3, 4));

        MathFunc mf = new MathFunc();
        System.out.println("Длина окружности (радиус 10) = " + mf.getCircleLength(10));
    }
}

