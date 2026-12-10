package pr24.task2;

public class MagicChair implements Chair {

    @Override
    public void sit() {
        System.out.println(
                "Вы сидите на магическом стуле. Он может исполнить желание!"
        );
    }

    @Override
    public String getType() {
        return "Магический стул";
    }
}
