package pr24.task2;

public class ChairFactoryDemo {

    public static void main(String[] args) {

        Client client = new Client();

        ChairFactory[] factories = {
                new VictorianChairFactory(),
                new MultifunctionalChairFactory(),
                new MagicChairFactory()
        };

        for (ChairFactory factory : factories) {

            Chair chair = factory.createChair();

            System.out.println("Создан: " + chair.getType());

            client.Sit(chair);

            System.out.println();
        }
    }
}
