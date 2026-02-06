package exception;

public class InvalidChoiceException extends RuntimeException {
    public InvalidChoiceException(int value) {
        super(value + " isn't a valid choice value.");
    }
}
