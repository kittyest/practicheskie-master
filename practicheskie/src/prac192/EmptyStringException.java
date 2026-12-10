package prac192;

// Пользовательское проверяемое исключение: студент не найден
public class StudentNotFoundException extends Exception {
    public StudentNotFoundException(String errorMessage) {
        super(errorMessage);
    }

    public StudentNotFoundException(String errorMessage, Throwable err) {
        super(errorMessage, err);
    }
}
