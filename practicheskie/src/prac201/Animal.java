package prac201;




import java.io.Serializable;

// Базовый класс Animal — должен реализовывать Serializable,
// чтобы параметр V мог расширять Animal и реализовывать Serializable
public class Animal implements Serializable {
    private String name;
    public Animal(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "Animal{name='" + name + "'}";
    }
}
