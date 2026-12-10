package prac185;

public class ThrowsDemo5 {
    public void getDetails(String key) {
        if (key == null) {
            throw new NullPointerException("null key in getDetails");
        }
        System.out.println("Data for " + key);
    }
}
