package task4;

import java.util.ArrayList;
import java.util.Scanner;

interface ShopOperations {
    void addComputer(String name);
    void removeComputer(String name);
    boolean findComputer(String name);
}

public class Shop implements ShopOperations {
    private ArrayList<String> computers = new ArrayList<>();

    @Override
    public void addComputer(String name) {
        computers.add(name);
        System.out.println("Компьютер '" + name + "' добавлен.");
    }

    @Override
    public void removeComputer(String name) {
        if (computers.remove(name)) {
            System.out.println("Компьютер '" + name + "' удален.");
        } else {
            System.out.println("Компьютер '" + name + "' не найден.");
        }
    }

    @Override
    public boolean findComputer(String name) {
        return computers.contains(name);
    }

    public void showAll() {
        System.out.println("Ассортимент магазина: " + computers);
    }

    public static void main(String[] args) {
        Shop shop = new Shop();
        Scanner scanner = new Scanner(System.in);

        System.out.print("Сколько компьютеров добавить в магазин? ");
        int n = Integer.parseInt(scanner.nextLine());

        for (int i = 0; i < n; i++) {
            System.out.print("Введите название компьютера №" + (i + 1) + ": ");
            String comp = scanner.nextLine();
            shop.addComputer(comp);
        }

        shop.showAll();

        System.out.print("\nВведите модель для поиска: ");
        String search = scanner.nextLine();
        if (shop.findComputer(search)) {
            System.out.println("Такой компьютер есть в наличии!");
        } else {
            System.out.println("Такого компьютера нет.");
        }

        System.out.print("\nВведите модель для удаления: ");
        String remove = scanner.nextLine();
        shop.removeComputer(remove);

        shop.showAll();
    }
}
