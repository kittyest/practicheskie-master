package prac186;

public class Main6 {
    public static void main(String[] args) {
        ThrowsDemo6 demo = new ThrowsDemo6();
        demo.printMessage("13");  // корректный вызов
        demo.printMessage(null);  // NullPointerException
    }
}
