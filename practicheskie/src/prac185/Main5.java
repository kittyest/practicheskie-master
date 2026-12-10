package prac185;

public class Main5 {
    public static void main(String[] args) {
        ThrowsDemo5 demo = new ThrowsDemo5();
        demo.getDetails(null); // выбросит NullPointerException
    }
}
