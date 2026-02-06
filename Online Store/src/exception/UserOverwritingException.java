package exception;

public class UserOverwritingException extends RuntimeException {
    public UserOverwritingException(String login) { super("User with login " + login +  " already exists."); }
}
