package student.management.exceptions;

/**
 * Thrown to indicate that a student's GPA is invalid.
 *
 * @author Muhammad Mukhtar Jibril
 * @version 1.0
 */
public class InvalidGPAException extends Exception {

    /**
     * Constructs a new InvalidGPAException with the specified detail message.
     *
     * @param message the detail message explaining the exception
     */
    public InvalidGPAException(String message) {

        super(message);

    }

}
