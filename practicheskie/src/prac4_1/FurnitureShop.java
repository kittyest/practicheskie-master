package prac4_1;

abstract class Furniture {
    protected String name;
    protected double price;

    public Furniture(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public abstract String getDescription();

    @Override
    public String toString() {
        return name + " (цена: " + price + " руб.) — " + getDescription();
    }
}

class Chair extends Furniture {
    private boolean hasSoftSeat; // Мягкое ли сиденье

    public Chair(String name, double price, boolean hasSoftSeat) {
        super(name, price);
        this.hasSoftSeat = hasSoftSeat;
    }

    @Override
    public String getDescription() {
        return "Удобный стул, мягкое сиденье: " + (hasSoftSeat ? "да" : "нет");
    }
}

class Table extends Furniture {
    private int seatsCount;

    public Table(String name, double price, int seatsCount) {
        super(name, price);
        this.seatsCount = seatsCount;
    }

    @Override
    public String getDescription() {
        return "Обеденный стол на " + seatsCount + " персон(ы)";
    }
}

public class FurnitureShop {
    private Furniture[] catalog;
    private int count = 0;

    public FurnitureShop(int maxItems) {
        catalog = new Furniture[maxItems];
    }

    public void addFurniture(Furniture item) {
        if (count < catalog.length) {
            catalog[count] = item;
            count++;
        }
    }

    public void showCatalog() {
        System.out.println("--- Каталог магазина мебели ---");
        for (int i = 0; i < count; i++) {
            System.out.println((i + 1) + ". " + catalog[i]);
        }
    }

    public static void main(String[] args) {
        FurnitureShop shop = new FurnitureShop(5);

        shop.addFurniture(new Chair("Стул офисный", 4500, true));
        shop.addFurniture(new Chair("Табурет деревянный", 1200, false));
        shop.addFurniture(new Table("Стол кухонный", 8900, 4));
        shop.addFurniture(new Table("Стол переговорный", 15000, 8));

        shop.showCatalog();
    }
}

