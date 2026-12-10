package prac192;

public class Student {
    private String name;
    private double averageMark;
    public Student(String name, double averageMark) {
        this.name = name;
        this.averageMark = averageMark;
    }

    public String getName() {
        return name;
    }

    public double getAverageMark() {
        return averageMark;
    }

    @Override
    public String toString() {
        return "Student{name='" + name + "', averageMark=" + averageMark + "}";
    }
}
