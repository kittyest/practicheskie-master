package prac4;

enum Season {
    WINTER(-10),
    SPRING(12),
    SUMMER(25) {
        @Override
        public String getDescription() {
            return "Теплое время года";
        }
    },
    AUTUMN(8);

    private final int avgTemp;

    Season(int avgTemp) {
        this.avgTemp = avgTemp;
    }

    public int getAvgTemp() {
        return avgTemp;
    }

    public String getDescription() {
        return "Холодное время года";
    }
}

public class SeasonsTest {

    public static void printLoveSeason(Season season) {
        switch (season) {
            case WINTER:
                System.out.println("Я люблю зиму");
                break;
            case SPRING:
                System.out.println("Я люблю весну");
                break;
            case SUMMER:
                System.out.println("Я люблю лето");
                break;
            case AUTUMN:
                System.out.println("Я люблю осень");
                break;
        }
    }

    public static void main(String[] args) {
        Season myFavorite = Season.SUMMER;
        System.out.println("--- Мое любимое время года ---");
        System.out.println("Сезон: " + myFavorite);
        System.out.println("Средняя температура: " + myFavorite.getAvgTemp() + "°C");
        System.out.println("Описание: " + myFavorite.getDescription());

        printLoveSeason(myFavorite);

        System.out.println("\n--- Все времена года ---");
        for (Season s : Season.values()) {
            System.out.println(s + " | Температура: " + s.getAvgTemp() + "°C | " + s.getDescription());
        }
    }
}

