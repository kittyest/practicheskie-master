package prac3;

import java.text.NumberFormat;
import java.util.Locale;
import java.util.Scanner;

public class CurrencyConverter {
    private double usdRate = 95.0;
    private double eurRate = 105.0;
    private double cnyRate = 13.5;
    private double gbpRate = 122.0;

    public double toUSD(double rubles) {
        return rubles / usdRate;
    }

    public double toEUR(double rubles) {
        return rubles / eurRate;
    }

    public double toCNY(double rubles) {
        return rubles / cnyRate;
    }

    public double toGBP(double rubles) {
        return rubles / gbpRate;
    }

    public static void main(String[] args) {
        CurrencyConverter converter = new CurrencyConverter();
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите сумму в рублях для конвертации: ");
        double rubles = scanner.nextDouble();

        NumberFormat usFormat = NumberFormat.getCurrencyInstance(Locale.US);
        NumberFormat frFormat = NumberFormat.getCurrencyInstance(Locale.FRANCE);
        NumberFormat cnFormat = NumberFormat.getCurrencyInstance(Locale.CHINA);
        NumberFormat ukFormat = NumberFormat.getCurrencyInstance(Locale.UK);

        System.out.println("\n--- Результат конвертации ---");
        System.out.println("В долларах (США):      " + usFormat.format(converter.toUSD(rubles)));
        System.out.println("В евро (Франция):      " + frFormat.format(converter.toEUR(rubles)));
        System.out.println("В юанях (Китай):       " + cnFormat.format(converter.toCNY(rubles)));
        System.out.println("В фунтах (Британия):   " + ukFormat.format(converter.toGBP(rubles)));
    }
}

