package prac204;

public class MainMatrix {
    public static void main(String[] args) {
// Матрицы для варианта 13 (целые числа)
        Integer[][] a = {
                {13, 2},
                {4, 5}
        };
        Integer[][] b = {
                {1, 3},
                {7, 13}
        };
        Matrix<Integer> m1 = new Matrix<>(a);
        Matrix<Integer> m2 = new Matrix<>(b);

        System.out.println("Матрица A:");
        m1.print();

        System.out.println("\nМатрица B:");
        m2.print();

        System.out.println("\nA + B:");
        m1.add(m2).print();

        System.out.println("\nA - B:");
        m1.subtract(m2).print();

        System.out.println("\nA * 13:");
        m1.multiplyByScalar(13).print();

        System.out.println("\nA * B:");
        m1.multiply(m2).print();
    }
}
