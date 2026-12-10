package pr24.task2;

public class VictorianChair implements Chair {

    @Override
    public void sit() {
        System.out.println("Вы сидите на викторианском стуле.");
    }

    @Override
    public String getType() {
        return "Викторианский стул";
    }
}
