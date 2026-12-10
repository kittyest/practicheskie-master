package prac184;

import java.util.Scanner;

public class Exception4 {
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
        } finally {
            System.out.println("Блок finally выполнен всегда.");
            myScanner.close();
        }
    }
}
