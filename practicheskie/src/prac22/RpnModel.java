package prac22;

public class RpnModel {
    private static final int STACK_CAPACITY = 100;

    public double evaluate(String expression) {
        if (expression == null || expression.trim().isEmpty()) {
            throw new IllegalArgumentException("Пустое выражение");
        }

        MyStack stack = new MyStack(STACK_CAPACITY);
        String[] tokens = expression.trim().split("\\s+");

        for (String token : tokens) {
            if (isOperator(token)) {
                double b = stack.pop();
                double a = stack.pop();
                double result;

                switch (token) {
                    case "+":
                        result = a + b;
                        break;
                    case "-":
                        result = a - b;
                        break;
                    case "*":
                        result = a * b;
                        break;
                    case "/":
                        if (b == 0) {
                            throw new ArithmeticException("Деление на ноль!");
                        }
                        result = a / b;
                        break;
                    default:
                        throw new IllegalArgumentException("Неизвестный оператор: " + token);
                }
                stack.push(result);
            } else {
                try {
                    double num = Double.parseDouble(token);
                    stack.push(num);
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Некорректный символ: " + token);
                }
            }
        }

        if (stack.getSize() != 1) {
            throw new IllegalArgumentException("Ошибка: не хватает операторов (в стеке осталось элементов: " + stack.getSize() + ")");
        }

        return stack.pop();
    }

    private boolean isOperator(String token) {
        return "+".equals(token) || "-".equals(token) || "*".equals(token) || "/".equals(token);
    }
}

