package pr24.task2;

public class MultifunctionalChair implements Chair {

    @Override
    public void sit() {
        System.out.println("Вы сидите на многофункциональном стуле.");
    }

    @Override
    public String getType() {
        return "Многофункциональный стул";
    }
}
