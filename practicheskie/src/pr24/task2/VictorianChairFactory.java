package pr24.task2;

public class VictorianChairFactory implements ChairFactory {

    @Override
    public Chair createChair() {
        return new VictorianChair();
    }
}
