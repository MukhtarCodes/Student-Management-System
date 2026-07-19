package student.management.exceptions;

/**
 * Thrown to indicate that a student's gender is invalid.
 *
 * @author Muhammad Mukhtar Jibril
 * @version 1.0
 */
public class InvalidGenderException extends Exception {

    /**
     * Constructs a new InvalidGenderException with the specified detail message.
     *
     * @param message the detail message explaining the exception
     */
    public InvalidGenderException(String message) {

        super(message);

    }

}
