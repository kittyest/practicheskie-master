package prac18;

import java.util.Scanner;

public class ThrowsDemo {

    public void getDetails(String key) {
        if (key == null) {
            throw new NullPointerException(
                    "null key in getDetails"
            );
        }
    }

    public void printMessage(String key) {
        String message = getDetailsMessage(key);
        System.out.println(message);
    }

    public String getDetailsMessage(String key) {
        if (key == null) {
            throw new NullPointerException(
                    "null key in getDetails"
            );
        }

        return "data for " + key;
    }

    public void getKey(Scanner scanner) {

        boolean success = false;

        while (!success) {
            try {
                System.out.print("Введите ключ: ");
                String key = scanner.nextLine();

                printDetails(key);

                success = true;

            } catch (Exception e) {
                System.out.println("Ошибка: " + e.getMessage());
                System.out.println("Попробуйте еще раз.");
            }
        }
    }

    public void printDetails(String key) throws Exception {
        try {
            String message = getDetailsChecked(key);
            System.out.println(message);

        } catch (Exception e) {
            throw e;
        }
    }

    private String getDetailsChecked(String key) throws Exception {

        if (key == null || key.isEmpty()) {
            throw new Exception("Key set to empty string");
        }

        return "data for " + key;
    }
}

