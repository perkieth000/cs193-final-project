package ListeningTimeCalculator;

/**
 * An extension of the Exception class that acts as a
 * way to determine if a day input for a ListenWeek
 * object is invalid.
 * 
 * @author Ethan Perkins
 * @version 1.0 - Nov 29, 2026
 */

public class InvalidDayException extends Exception {
    public InvalidDayException() {
        super();
    }

    public InvalidDayException(String message) {
        super(message);
    }
}
