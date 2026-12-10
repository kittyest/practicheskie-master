package prac6;

interface Nameable {
    String getName();
}

class Planet implements Nameable {
    private String name;

    public Planet(String name) {
        this.name = name;
    }

    @Override
    public String getName() {
        return "Планета: " + name;
    }
}

class Car implements Nameable {
    private String brand;

    public Car(String brand) {
        this.brand = brand;
    }

    @Override
    public String getName() {
        return "Машина: " + brand;
    }
}

class Animal implements Nameable {
    private String petName;

    public Animal(String petName) {
        this.petName = petName;
    }

    @Override
    public String getName() {
        return "Животное: " + petName;
    }
}

public class NameableTest {
    public static void main(String[] args) {
        Nameable p = new Planet("Марс");
        Nameable c = new Car("Porsche");
        Nameable a = new Animal("Кот Барсик");

        System.out.println(p.getName());
        System.out.println(c.getName());
        System.out.println(a.getName());
    }
}

