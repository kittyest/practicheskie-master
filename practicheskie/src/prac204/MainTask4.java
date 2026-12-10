package prac204;

public class MainTask4 {
    public static void main(String[] args) {
// MinMax — массив целых чисел
        Integer[] numbers = {13, 5, 8, 21, 3, 13, 7};
        MinMax<Integer> intMinMax = new MinMax<>(numbers);
        System.out.println("Min: " + intMinMax.min());
        System.out.println("Max: " + intMinMax.max());
// MinMax — массив строк
        String[] words = {"яблоко", "банан", "вишня", "абрикос"};
        MinMax<String> strMinMax = new MinMax<>(words);
        System.out.println("Min (строка): " + strMinMax.min());
        System.out.println("Max (строка): " + strMinMax.max());

        // Калькулятор — числа разных типов
        System.out.println("sum(13, 2.5) = " + Kalkulyator.sum(13, 2.5));
        System.out.println("multiply(13, 2.5) = " + Kalkulyator.multiply(13, 2.5));
        System.out.println("divide(13, 2.5) = " + Kalkulyator.divide(13, 2.5));
        System.out.println("subtraction(13, 2.5) = " + Kalkulyator.subtraction(13, 2.5));
    }
}
