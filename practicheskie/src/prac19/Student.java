package prac19;

public class Student implements StudentRecord {

    private String fullName;
    private double gpa;

    public Student(String fullName, double gpa) {
        if (fullName == null || fullName.trim().isEmpty()) {
            throw new EmptyStringException(
                    "ФИО студента не может быть пустым!"
            );
        }

        this.fullName = fullName;
        this.gpa = gpa;
    }

    @Override
    public String getFullName() {
        return fullName;
    }

    @Override
    public double getGpa() {
        return gpa;
    }

    @Override
    public int compareTo(StudentRecord other) {
        return Double.compare(other.getGpa(), this.gpa);
    }

    @Override
    public String toString() {
        return String.format(
                "Студент: %-30s | Средний балл: %.2f",
                fullName, gpa
        );
    }
}

