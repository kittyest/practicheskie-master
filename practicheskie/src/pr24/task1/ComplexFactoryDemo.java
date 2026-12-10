package pr24.task1;

public class ComplexFactoryDemo {

    public static void main(String[] args) {

        ComplexAbstractFactory factory = new ConcreteFactory();

        Complex first = factory.createComplex();

        Complex second = factory.createComplex(3, -4);

        System.out.println("Число по умолчанию: " + first);

        System.out.println("Созданное число: " + second);
    }
}
