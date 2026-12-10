package prac14;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RegexTasks {
    public static void main(String[] args) {

        //ЗАДАНИЕ 2
        // Проверить, является ли строка точно "abcdefghijklmnopqrstuv18340"
        System.out.println("=== ЗАДАНИЕ 2 ===");
        String regex2 = "^abcdefghijklmnopqrstuv18340$";
        String test2_ok = "abcdefghijklmnopqrstuv18340";
        String test2_bad = "abcdefghijklmnoasdfasdpqrstuv18340";

        System.out.println(test2_ok + " -> " + Pattern.matches(regex2, test2_ok));   // true
        System.out.println(test2_bad + " -> " + Pattern.matches(regex2, test2_bad)); // false

        // ЗАДАНИЕ 3
        // Извлечь из текста правильные цены в USD, RUB, EU
        System.out.println("\n=== ЗАДАНИЕ 3 (Извлечение цен) ===");
        String textPrices = "Список цен: 25.98 USD, 100 RUB, 44 ERR, 0.004 EU, 15.50 EU.";
        // Шаблон: целое или число с 1-2 знаками после точки + пробел + валюта (USD, RUB или EU)
        Pattern pricePattern = Pattern.compile("\\b\\d+(\\.\\d{1,2})?\\s+(USD|RUB|EU)\\b");
        Matcher priceMatcher = pricePattern.matcher(textPrices);

        while (priceMatcher.find()) {
            System.out.println("Найдена цена: " + priceMatcher.group());
        }

        // ЗАДАНИЕ 4
        // Проверить, есть ли в тексте цифры, за которыми стоит знак «+»
        System.out.println("\n=== ЗАДАНИЕ 4 (Проверка цифр со знаком '+') ===");
        String exprOk = "(1 + 8) - 9 / 4";
        String exprBad = "6 / 5 - 2 * 9";

        Pattern plusPattern = Pattern.compile("\\d+\\s*\\+");
        System.out.println(exprOk + " -> " + plusPattern.matcher(exprOk).find());   // true
        System.out.println(exprBad + " -> " + plusPattern.matcher(exprBad).find()); // false
    }
}

