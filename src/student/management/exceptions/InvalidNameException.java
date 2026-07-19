package student.management.exceptions;

/**
 * Thrown to indicate that a student's name is invalid.
 *
 * @author Muhammad Mukhtar Jibril
 * @version 1.0
 */
public class InvalidNameException extends Exception {

    /**
     * Constructs a new InvalidNameException with the specified detail message.
     *
     * @param message the detail message explaining the exception
     */
    public InvalidNameException(String message) {

        super(message);

    }

}
