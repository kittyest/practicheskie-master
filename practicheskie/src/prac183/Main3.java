package prac183;

import java.util.Scanner;

public class Exception3 {
    public void exceptionDemo() {
        Scanner myScanner = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        String intString = myScanner.next();
        try {
            int i = Integer.parseInt(intString);
            System.out.println(2 / i);
        } catch (NumberFormatException e) {
            System.out.println("Не целое число!");
        } catch (ArithmeticException e) {
            System.out.println("Деление на ноль!");
        } catch (Exception e) {
            // Общий catch — последним
            System.out.println("Общее исключение: " + e.getMessage());
        }
    }
}
