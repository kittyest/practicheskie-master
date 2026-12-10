package prac191;
import java.util.Scanner;

public class OnlinePurchase {
    // Проверка ИНН: 10 или 12 цифр (для варианта 13 — ИНН должен начинаться с 13)
    private static boolean isValidInn(String inn) {
        if (inn == null || inn.isEmpty()) {
            return false;
        }
        // только цифры
        if (!inn.matches("\\d{10}|\\d{12}")) {
            return false;
        }
        // для варианта 13: ИНН должен начинаться с "13"
        return inn.startsWith("13");
    }

    // Оформление заказа
    public static void makePurchase(String fio, String inn) throws InvalidInnException {
        System.out.println("Клиент: " + fio);

        if (!isValidInn(inn)) {
            throw new InvalidInnException("Недействительный ИНН: " + inn);
        }

        System.out.println("Заказ успешно оформлен. ИНН: " + inn);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите ФИО: ");
        String fio = scanner.nextLine();

        System.out.print("Введите ИНН: ");
        String inn = scanner.nextLine();

        try {
            makePurchase(fio, inn);
        } catch (InvalidInnException e) {
            System.out.println("Ошибка оформления заказа: " + e.getMessage());
            System.out.println("Причина: " + e.getCause());
        } finally {
            scanner.close();
        }
    }
}