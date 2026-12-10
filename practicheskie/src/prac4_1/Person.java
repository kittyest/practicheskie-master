package prac4_1;

public class Person {
    private String fullName;
    private int age;

    public Person() {
        this.fullName = "Неизвестный";
        this.age = 0;
    }

    public Person(String fullName, int age) {
        this.fullName = fullName;
        this.age = age;
    }

    public void move() {
        System.out.println(fullName + " (возраст: " + age + ") идет.");
    }

    public void talk() {
        System.out.println(fullName + " (возраст: " + age + ") говорит.");
    }

    public static void main(String[] args) {
        Person person1 = new Person();

        Person person2 = new Person("Анна Смирнова", 19);

        person1.move();
        person1.talk();

        System.out.println();

        person2.move();
        person2.talk();
    }
}

