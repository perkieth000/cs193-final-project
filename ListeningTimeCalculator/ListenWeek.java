package ListeningTimeCalculator;

import java.time.*;

/**
 * Stores the information for a week of music listened 
 * to that will be stored in the weeks.txt file via the
 * ListeningTimeCalculator class
 * 
 * @author Ethan Perkins
 * @version 1.0 - Nov 29, 2026
 */

public class ListenWeek {
    private LocalDate weekStart;
    private int minutesListened;

    /**
     * Creates a Week object and defines all properties and values
     * required for the week to be documented for the rest of the
     * program.
     * 
     * @param year year of the start of the week
     * @param month month of the start of the week
     * @param day day of the start of the week
     * @param minutesListened minutes listened to music this week
     * @throws InvalidDayException errors if starting day is not a Monday
     */
    public ListenWeek(int year, int month, int day, int minutesListened) throws InvalidDayException {
        isMonday(LocalDate.of(year, month, day));
        this.weekStart = LocalDate.of(year, month, day);
        this.minutesListened = minutesListened;
    }

    /**
     * Creates a Week object without defining the amount of minutes
     * listened to music that week, sets minutesListened to 0.
     * 
     * @param year year of the start of the week
     * @param month month of the start of the week
     * @param day day of the start of the week
     * @throws InvalidDayException errors if starting day is not a Monday
     */
    public ListenWeek(int year, int month, int day) throws InvalidDayException {
        isMonday(LocalDate.of(year, month, day));
        this.weekStart = LocalDate.of(year, month, day);
        minutesListened = 0;
    }

    /**
     * Creates a Week object with the format output by the toString()
     * method.
     * 
     * @param weekString toString() format of the week date
     * @throws InvalidDayException errors if starting day is not Monday
     * or Integer parsing error
     */
    public ListenWeek(String weekString) throws InvalidDayException {
        if (weekString.contains(" - ")) {
            try {
                String[] stringArray = weekString.split(" - ");
                
                String[] weekArray = stringArray[0].split("/");
                int year = Integer.parseInt(weekArray[2]);
                int month = Integer.parseInt(weekArray[0]);
                int day = Integer.parseInt(weekArray[1]);
                isMonday(LocalDate.of(year, month, day));
                this.weekStart = LocalDate.of(year, month, day);
                this.minutesListened = Integer.parseInt(stringArray[1]);
            } catch (Exception e) {
                throw new InvalidDayException();
            }
        } else {
            try {
                String[] weekArray = weekString.split("/");
                int year = Integer.parseInt(weekArray[2]);
                int month = Integer.parseInt(weekArray[0]);
                int day = Integer.parseInt(weekArray[1]);
                isMonday(LocalDate.of(year, month, day));
                this.weekStart = LocalDate.of(year, month, day);
                minutesListened = 0;
            } catch (Exception e) {
                throw new InvalidDayException();
            }
        }
    }

    /**
     * Gets the LocalDate object of the start of the week.
     * 
     * @return the start of the week
     */
    public LocalDate getDate() {
        return weekStart;
    }

    /**
     * Gets the amount of minutes listened to music this week.
     * 
     * @return the amount of minutes listened to this week (-1 if undefined)
     */
    public int getMinutesListened() {
        return minutesListened;
    }

    /**
     * Determines if this week takes place chronologically before the
     * other week inputted.
     * 
     * @param week the Week being compared to this week
     * @return true if this week happens chronologically before the other week, otherwise false
     */
    public boolean isBefore(ListenWeek week) {
        if (this.weekStart.isBefore(week.getDate())) {
            return true;
        }
        return false;
    }

    /**
     * Throws an InvalidDayException when the LocalDate inputted
     * is not a Monday, the first day of the week.
     * 
     * @param date LocalDate being checked
     * @throws InvalidDayException thrown if date is not a Monday
     */
    public void isMonday(LocalDate date) throws InvalidDayException {
        if (date.getDayOfWeek().getValue() != 1) {
            throw new InvalidDayException("The starting day inputted was not a Monday.");
        }
    }

    /**
     * Determines if this week has a higher minutesListened value
     * than that of the parameter week.
     * 
     * @param week the Week being compared to this week
     * @return true if this minutesListened is greater than that of the parameter Week
     */
    public boolean listenedMoreThan(ListenWeek week) {
        return this.minutesListened > week.getMinutesListened();
    }

    /**
     * Sets the minutesListened field to whatever is passed as an
     * argument.
     * 
     * @param minutesListened minutes listened to music this week
     */
    public void setMinutesListened(int minutesListened) {
        this.minutesListened = minutesListened;
    }

    @Override 
    public String toString() {
        String result = String.format("%d/%d/%d", weekStart.getMonthValue(), weekStart.getDayOfMonth(), weekStart.getYear());
        if (minutesListened >= 0) {
            result += " - " + minutesListened;
        }
        return result;
    }
}
