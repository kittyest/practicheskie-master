package prac191;

// Пользовательское проверяемое исключение для недействительного ИНН
public class InvalidInnException extends Exception {
    public InvalidInnException(String errorMessage) {
        super(errorMessage);
    }

    public InvalidInnException(String errorMessage, Throwable err) {
        super(errorMessage, err);
    }
}