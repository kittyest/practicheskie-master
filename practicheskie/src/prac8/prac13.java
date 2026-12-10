package prac13;

import java.util.*;

// ЗАДАНИЕ 2: Класс Person (Фамилия И.О. через быстрый StringBuilder)
class Person {
    private String lastName;
    private String firstName;
    private String middleName;

    public Person(String lastName, String firstName, String middleName) {
        this.lastName = lastName;
        this.firstName = firstName;
        this.middleName = middleName;
    }

    public String getShortName() {
        StringBuilder sb = new StringBuilder(lastName);
        if (firstName != null && !firstName.isEmpty()) {
            sb.append(" ").append(firstName.charAt(0)).append(".");
        }
        if (middleName != null && !middleName.isEmpty()) {
            sb.append(middleName.charAt(0)).append(".");
        }
        return sb.toString();
    }
}

// ЗАДАНИЕ 3: Класс Address (через split и через StringTokenizer)
class Address {
    private String country, region, city, street, house, building, flat;

    // а) Разделитель только запятая (split)
    public void parseWithSplit(String str) {
        String[] parts = str.split(",");
        if (parts.length >= 7) {
            country = parts[0].trim();
            region = parts[1].trim();
            city = parts[2].trim();
            street = parts[3].trim();
            house = parts[4].trim();
            building = parts[5].trim();
            flat = parts[6].trim();
        }
    }

    // б) Разделитель любой из символов , . ; - (StringTokenizer)
    public void parseWithTokenizer(String str) {
        StringTokenizer st = new StringTokenizer(str, ",.;-");
        if (st.countTokens() >= 7) {
            country = st.nextToken().trim();
            region = st.nextToken().trim();
            city = st.nextToken().trim();
            street = st.nextToken().trim();
            house = st.nextToken().trim();
            building = st.nextToken().trim();
            flat = st.nextToken().trim();
        }
    }

    @Override
    public String toString() {
        return String.format("Адрес: [%s, %s, г. %s, ул. %s, д. %s, корп. %s, кв. %s]",
                country, region, city, street, house, building, flat);
    }
}

// ЗАДАНИЕ 4: Класс Shirt (Рубашки)
class Shirt {
    private String id, description, color, size;

    public Shirt(String line) {
        String[] parts = line.split(",");
        this.id = parts[0].trim();
        this.description = parts[1].trim();
        this.color = parts[2].trim();
        this.size = parts[3].trim();
    }

    @Override
    public String toString() {
        return "Артикул: " + id + " | Модель: " + description + " | Цвет: " + color + " | Размер: " + size;
    }
}

public class StringTasks {

    // ЗАДАНИЕ 1: Все операции со строкой "I like Java!!!"
    public static void task1(String s) {
        System.out.println("Исходная строка: " + s);
        System.out.println("Последний символ: " + s.charAt(s.length() - 1));
        System.out.println("Заканчивается на '!!!': " + s.endsWith("!!!"));
        System.out.println("Начинается на 'I like': " + s.startsWith("I like"));
        System.out.println("Содержит 'Java': " + s.contains("Java"));
        System.out.println("Позиция 'Java': " + s.indexOf("Java"));
        System.out.println("Замена 'a' на 'o': " + s.replace('a', 'o'));
        System.out.println("Верхний регистр: " + s.toUpperCase());
        System.out.println("Нижний регистр: " + s.toLowerCase());
        int idx = s.indexOf("Java");
        System.out.println("Вырезано 'Java': " + s.substring(idx, idx + 4));
    }

    // ЗАДАНИЕ 5: Форматирование телефонного номера
    public static String formatPhone(String phone) {
        String digits = phone.startsWith("+") ? phone.substring(1) : phone;
        String number10 = digits.substring(digits.length() - 10);
        String countryCode = phone.startsWith("+")
                ? digits.substring(0, digits.length() - 10)
                : "7"; // Если начинается с 8 для России -> код 7
        return String.format("+%s %s-%s-%s",
                countryCode,
                number10.substring(0, 3),
                number10.substring(3, 6),
                number10.substring(6, 10));
    }

    // ЗАДАНИЕ 6: Цепочка слов (последняя буква = первая буква следующего слова)
    public static String getLine(String... words) {
        if (words == null || words.length == 0) return "";
        List<String> list = new ArrayList<>(Arrays.asList(words));
        StringBuilder result = new StringBuilder(list.remove(0));

        boolean found = true;
        while (!list.isEmpty() && found) {
            found = false;
            char lastChar = Character.toLowerCase(result.charAt(result.length() - 1));
            for (int i = 0; i < list.size(); i++) {
                String w = list.get(i);
                if (Character.toLowerCase(w.charAt(0)) == lastChar) {
                    result.append(" ").append(w);
                    list.remove(i);
                    found = true;
                    break;
                }
            }
        }
        return result.toString();
    }

    public static void main(String[] args) {
        System.out.println("=== ЗАДАНИЕ 1 ===");
        task1("I like Java!!!");

        System.out.println("\n=== ЗАДАНИЕ 2 (Person ФИО) ===");
        System.out.println(new Person("Иванов", "Иван", "Иванович").getShortName());
        System.out.println(new Person("Петров", "Петр", "").getShortName());
        System.out.println(new Person("Смирнова", null, null).getShortName());

        System.out.println("\n=== ЗАДАНИЕ 3 (Адреса) ===");
        Address addr = new Address();
        addr.parseWithSplit("Россия, Московская обл, Москва, Тверская, 10, 1, 25");
        System.out.println(addr);
        addr.parseWithTokenizer("Россия; ЛО. Санкт-Петербург, Невский-15; 2, 40");
        System.out.println(addr);

        System.out.println("\n=== ЗАДАНИЕ 4 (Массив рубашек Shirt) ===");
        String[] shirtsData = {
                "S001,Black Polo Shirt,Black,XL",
                "S002,Black Polo Shirt,Black,L",
                "S003,Blue Polo Shirt,Blue,XL",
                "S004,Blue Polo Shirt,Blue,M",
                "S005,Tan Polo Shirt,Tan,XL",
                "S006,Black T-Shirt,Black,XL",
                "S007,White T-Shirt,White,XL",
                "S008,White T-Shirt,White,L",
                "S009,Green T-Shirt,Green,S",
                "S010,Orange T-Shirt,Orange,S",
                "S011,Maroon Polo Shirt,Maroon,S"
        };
        for (String s : shirtsData) {
            System.out.println(new Shirt(s));
        }

        System.out.println("\n=== ЗАДАНИЕ 5 (Телефоны) ===");
        System.out.println(formatPhone("+79175655655"));
        System.out.println(formatPhone("+104289652211"));
        System.out.println(formatPhone("89175655655"));

        System.out.println("\n=== ЗАДАНИЕ 6 (Цепочка слов типа Города) ===");
        System.out.println(getLine("Киев", "Вена", "Нью-Йорк", "Амстердам", "Мельбурн"));
    }
}
