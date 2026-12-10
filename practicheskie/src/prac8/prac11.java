package prac11;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.*;

// Класс для Задания 3: Студент с датой рождения и форматированным выводом
class StudentWithBirthDate {
    private String name;
    private Date birthDate;

    public StudentWithBirthDate(String name, Date birthDate) {
        this.name = name;
        this.birthDate = birthDate;
    }

    // Метод возвращает дату рождения в выбранном формате (SHORT, MEDIUM, FULL)
    public String formatBirthDate(int style) {
        DateFormat df = DateFormat.getDateInstance(style, new Locale("ru"));
        return df.format(birthDate);
    }

    @Override
    public String toString() {
        return "Студент: " + name + " | Дата рождения (средний формат): " + formatBirthDate(DateFormat.MEDIUM);
    }
}

public class DateTasks {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        // ==================== ЗАДАНИЕ 1 ====================
        System.out.println("=== ЗАДАНИЕ 1: Разработчик и даты ===");
        System.out.println("Фамилия разработчика: Иванова");
        Date receivedDate = new Date(1700000000000L); // Дата получения задания
        Date submittedDate = new Date(System.currentTimeMillis()); // Текущая дата сдачи
        System.out.println("Дата получения задания: " + receivedDate);
        System.out.println("Дата сдачи задания:     " + submittedDate);

        // ==================== ЗАДАНИЕ 2 ====================
        System.out.println("\n=== ЗАДАНИЕ 2: Сравнение текущей даты с введенной ===");
        System.out.print("Введите дату в формате дд.ММ.гггг (например, 25.12.2026): ");
        String userDateStr = scanner.nextLine();
        SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy");
        Date userDate = sdf.parse(userDateStr);
        Date now = new Date();
        if (userDate.after(now)) {
            System.out.println("Введенная дата находится в БУДУЩЕМ относительно текущего времени.");
        } else if (userDate.before(now)) {
            System.out.println("Введенная дата находится в ПРОШЛОМ относительно текущего времени.");
        } else {
            System.out.println("Даты совпадают!");
        }

        // ==================== ЗАДАНИЕ 3 ====================
        System.out.println("\n=== ЗАДАНИЕ 3: Студент с форматами даты рождения ===");
        Calendar birthCal = new GregorianCalendar(2005, Calendar.MAY, 15);
        StudentWithBirthDate student = new StudentWithBirthDate("Анна", birthCal.getTime());
        System.out.println(student);
        System.out.println("Короткий формат: " + student.formatBirthDate(DateFormat.SHORT));
        System.out.println("Полный формат:   " + student.formatBirthDate(DateFormat.FULL));

        // ==================== ЗАДАНИЕ 4 ====================
        System.out.println("\n=== ЗАДАНИЕ 4: Формирование Date и Calendar по вводу ===");
        System.out.print("Введите Год Месяц(1-12) Число Часы Минуты через пробел (например: 2026 11 2 14 30): ");
        int year = scanner.nextInt();
        int month = scanner.nextInt() - 1; // В Calendar месяцы с 0 до 11
        int day = scanner.nextInt();
        int hour = scanner.nextInt();
        int minute = scanner.nextInt();

        Calendar cal = Calendar.getInstance();
        cal.set(year, month, day, hour, minute, 0);
        Date customDate = cal.getTime();
        System.out.println("Сформированный объект Date:     " + customDate);
        System.out.println("Сформированный объект Calendar: " + cal.get(Calendar.YEAR) + "-" + (cal.get(Calendar.MONTH) + 1) + "-" + cal.get(Calendar.DAY_OF_MONTH));

        // ==================== ЗАДАНИЕ 5 ====================
        System.out.println("\n=== ЗАДАНИЕ 5: Сравнение скорости ArrayList и LinkedList ===");
        List<Integer> arrayList = new ArrayList<>();
        List<Integer> linkedList = new LinkedList<>();
        int count = 50000;

        // 1. Добавление
        long start = System.nanoTime();
        for (int i = 0; i < count; i++) arrayList.add(i);
        long arrayAdd = System.nanoTime() - start;

        start = System.nanoTime();
        for (int i = 0; i < count; i++) linkedList.add(i);
        long linkedAdd = System.nanoTime() - start;

        // 2. Вставка в начало
        start = System.nanoTime();
        arrayList.add(0, 999);
        long arrayInsert = System.nanoTime() - start;

        start = System.nanoTime();
        linkedList.add(0, 999);
        long linkedInsert = System.nanoTime() - start;

        // 3. Поиск
        start = System.nanoTime();
        arrayList.contains(25000);
        long arraySearch = System.nanoTime() - start;

        start = System.nanoTime();
        linkedList.contains(25000);
        long linkedSearch = System.nanoTime() - start;

        // 4. Удаление из начала
        start = System.nanoTime();
        arrayList.remove(0);
        long arrayRemove = System.nanoTime() - start;

        start = System.nanoTime();
        linkedList.remove(0);
        long linkedRemove = System.nanoTime() - start;

        System.out.println("Добавление 50к элементов: ArrayList = " + arrayAdd / 1000 + " мкс | LinkedList = " + linkedAdd / 1000 + " мкс");
        System.out.println("Вставка в начало:         ArrayList = " + arrayInsert + " нс  | LinkedList = " + linkedInsert + " нс");
        System.out.println("Поиск элемента:           ArrayList = " + arraySearch + " нс  | LinkedList = " + linkedSearch + " нс");
        System.out.println("Удаление из начала:       ArrayList = " + arrayRemove + " нс  | LinkedList = " + linkedRemove + " нс");
    }
}
