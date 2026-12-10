package task9;

import java.util.Scanner;

public class Poker {
    public static void main(String[] args) {
        int cardsPerPlayer = 5;
        Scanner scanner = new Scanner(System.in);

        String[] suits = {"Пик ♠", "Бубен ♦", "Червей ♥", "Треф ♣"};
        String[] ranks = {"2", "3", "4", "5", "6", "7", "8", "9", "10", "Валет", "Дама", "Король", "Туз"};

        int totalCards = suits.length * ranks.length;

        System.out.print("Введите количество игроков: ");
        int n = scanner.nextInt();

        if (n <= 0) {
            System.out.println("Игроков должно быть больше нуля!");
            return;
        }
        if (cardsPerPlayer * n > totalCards) {
            System.out.println("Слишком много игроков! Карт в колоде на всех не хватит (максимум 10 игроков).");
            return;
        }

        String[] deck = new String[totalCards];
        int index = 0;
        for (String rank : ranks) {
            for (String suit : suits) {
                deck[index] = rank + " " + suit;
                index++;
            }
        }

        for (int i = 0; i < totalCards; i++) {
            int randomIndex = i + (int) (Math.random() * (totalCards - i));
            String temp = deck[randomIndex];
            deck[randomIndex] = deck[i];
            deck[i] = temp;
        }

        System.out.println("\n--- Раздача карт ---");
        for (int i = 0; i < n * cardsPerPlayer; i++) {
            System.out.println(deck[i]);

            if ((i + 1) % cardsPerPlayer == 0) {
                System.out.println();
            }
        }
    }
}

