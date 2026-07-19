package student.management.exceptions;

/**
 * Thrown to indicate that a student's age is invalid.
 *
 * @author Muhammad Mukhtar Jibril
 * @version 1.0
 */
public class InvalidAgeException extends Exception {

    /**
     * Constructs a new InvalidAgeException with the specified detail message.
     *
     * @param message the detail message explaining the exception
     */
    public InvalidAgeException(String message) {

        super(message);

    }

}
