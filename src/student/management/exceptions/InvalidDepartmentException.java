package student.management.exceptions;

/**
 * Thrown to indicate that a student's department is invalid.
 *
 * @author Muhammad Mukhtar Jibril
 * @version 1.0
 */
public class InvalidDepartmentException extends Exception {

    /**
     * Constructs a new InvalidDepartmentException with the specified detail message.
     *
     * @param message the detail message explaining the exception
     */
    public InvalidDepartmentException(String message) {

        super(message);

    }

}
