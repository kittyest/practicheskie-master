package prac19;

import java.util.Scanner;

public class OnlineOrderDemo {

    public static void validateInn(String inn)
            throws InvalidInnException {

        if (inn == null || !inn.matches("\\d{12}")) {
            throw new InvalidInnException(
                    "ИНН должен содержать ровно 12 цифр!"
            );
        }
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите ФИО клиента: ");
        String fio = scanner.nextLine();

        System.out.print("Введите 12-значный ИНН: ");
        String inn = scanner.nextLine();

        try {
            if (fio == null || fio.trim().isEmpty()) {
                throw new InvalidInnException(
                        "ФИО клиента не может быть пустым!"
                );
            }

            validateInn(inn);

            System.out.println("\nЗаказ успешно оформлен!");
            System.out.println("Клиент: " + fio);
            System.out.println("ИНН: " + inn);

        } catch (InvalidInnException e) {
            System.out.println("Ошибка оформления заказа!");
            System.out.println(e.getMessage());
        }
    }
}

