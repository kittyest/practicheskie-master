package prac22;

public class RpnTests {
    public static void main(String[] args) {
        RpnModel model = new RpnModel();

        System.out.println("=== 1. Тесты корректных выражений ===");
        testValid(model, "2 3 +", 5.0);
        testValid(model, "2 3 * 4 5 * +", 26.0);
        testValid(model, "2 3 4 5 6 * + - /", -0.06451612903225806);
        testValid(model, "10 2 / 3 -", 2.0);

        System.out.println("\n=== 2. Тесты защиты от дурака ===");
        testError(model, "1 2 + *", "Невозможно выполнить POP для пустого стека");
        testError(model, "5 0 /", "Деление на ноль!");
        testError(model, "", "Пустое выражение");
        testError(model, "2 3 4 +", "Ошибка: не хватает операторов");
        testError(model, "2 abc +", "Некорректный символ");

        System.out.println("\n=== 3. Тест переполнения стека ===");
        try {
            MyStack smallStack = new MyStack(2);
            smallStack.push(1);
            smallStack.push(2);
            smallStack.push(3);
            System.out.println("[FAIL] Переполнение не перехвачено");
        } catch (IllegalStateException e) {
            System.out.println("[PASS] Переполнение перехвачено: " + e.getMessage());
        }
    }

    private static void testValid(RpnModel model, String expr, double expected) {
        double actual = model.evaluate(expr);
        boolean ok = Math.abs(actual - expected) < 1e-6;
        System.out.println((ok ? "[PASS] " : "[FAIL] ") + expr + " = " + actual + " (ожидалось " + expected + ")");
    }

    private static void testError(RpnModel model, String expr, String expectedPart) {
        try {
            model.evaluate(expr);
            System.out.println("[FAIL] Ожидалась ошибка для: \"" + expr + "\"");
        } catch (Exception e) {
            boolean ok = e.getMessage() != null && e.getMessage().contains(expectedPart);
            System.out.println((ok ? "[PASS] " : "[FAIL] ") + "\"" + expr + "\" -> " + e.getMessage());
        }
    }
}

